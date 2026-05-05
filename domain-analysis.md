# Análise de Domínio — Movie Roulette Backend

> Documento gerado para permitir reimplementação completa em Java.
> Cobertura: modelo de dados, regras de negócio, casos de uso, fluxos, arquitetura e proposta Java.

---

## 1. MODELO DE DADOS

### Entidade: Movie

Tabela: `movies`

| Campo        | Tipo SQL             | Restrições                            | Observações                         |
|-------------|----------------------|---------------------------------------|-------------------------------------|
| `id`        | `SERIAL`             | PRIMARY KEY, NOT NULL, auto-increment | Identificador único e imutável      |
| `title`     | `TEXT`               | NOT NULL                              | Título do filme, sem unicidade      |
| `genres`    | `TEXT[]`             | NOT NULL, DEFAULT `'{}'`              | Array de strings; pode ser vazio    |
| `status`    | `movie_status` (enum)| NOT NULL, DEFAULT `'pending'`         | Domínio restrito: ver abaixo        |
| `created_at`| `TIMESTAMP`          | NOT NULL, DEFAULT `NOW()`             | Definido na inserção, imutável      |

**Enum `movie_status`** (tipo PostgreSQL nativo):
- `pending` — filme aguardando ser sorteado ou assistido
- `watched` — filme marcado como assistido pelo usuário
- `next` — valor legado; presença no schema, sem uso ativo no fluxo atual

**Relacionamentos:** nenhum. O sistema possui uma única entidade sem FK.

**Regras implícitas no modelo:**
- `genres` é um array nativo do PostgreSQL — filtragem usa `array_contains`, não JOIN
- `created_at` é gerado automaticamente e nunca deve ser alterado via API
- Não há unicidade por título — filmes duplicados são permitidos
- O enum `next` existe no banco mas a lógica atual não o usa; foi substituído por estado local no frontend

---

## 2. REGRAS DE NEGÓCIO

### RN-01 — Status padrão na criação
- **Regra:** Todo filme criado sem `status` explícito recebe `pending` como valor padrão.
- **Contexto:** Endpoint `POST /movies`.
- **Impacto:** Garante que novos filmes entrem imediatamente no pool de sorteio.

### RN-02 — Status aceitos na criação
- **Regra:** O campo `status` no corpo da criação é opcional. Se fornecido, deve ser um dos três valores do enum.
- **Contexto:** Endpoint `POST /movies`.
- **Impacto:** Permite inserção direta com status `watched` (e.g. filmes já vistos ao popular a lista inicial).

### RN-03 — Sorteio restringe-se a filmes pendentes
- **Regra:** O endpoint de sorteio filtra exclusivamente filmes com `status = 'pending'`. Filmes `watched` ou `next` são ignorados.
- **Contexto:** Endpoint `POST /movies/draw`.
- **Impacto:** Evita resortear filmes já assistidos.

### RN-04 — Sorteio é não-destrutivo
- **Regra:** O sorteio **não altera nenhum campo** do filme selecionado no banco de dados. É uma operação de leitura que retorna uma sugestão aleatória.
- **Contexto:** Endpoint `POST /movies/draw`.
- **Impacto:** Múltiplos sorteios consecutivos não corrompem o estado dos filmes. O mesmo filme pode ser sorteado repetidamente até que o usuário aja.

### RN-05 — Status só muda por ação explícita do usuário
- **Regra:** A única forma de alterar o status de um filme para `watched` é via `PATCH /movies/:id` com `{ "status": "watched" }` explícito.
- **Contexto:** Endpoint `PATCH /movies/:id`.
- **Impacto:** Separa a intenção de "sugerir um filme" da intenção de "registrar que assistiu".

### RN-06 — Sem filmes pendentes, sorteio retorna erro
- **Regra:** Se não houver nenhum filme com `status = 'pending'`, o sorteio retorna HTTP 404 com mensagem de erro.
- **Contexto:** Endpoint `POST /movies/draw`.
- **Impacto:** O cliente deve tratar esse estado e exibir mensagem amigável ao usuário.

### RN-07 — Atualização parcial (PATCH semântico)
- **Regra:** O `PATCH /movies/:id` aceita qualquer subconjunto dos campos `title`, `genres`, `status`. Apenas os campos presentes no corpo são atualizados; os ausentes são preservados.
- **Contexto:** Endpoint `PATCH /movies/:id`.
- **Impacto:** Permite atualizar somente o status sem precisar reenviar título e gêneros.

### RN-08 — Exclusão verifica existência
- **Regra:** Ao deletar um filme, o sistema verifica se o ID existe. Se não existir, retorna HTTP 404.
- **Contexto:** Endpoint `DELETE /movies/:id`.
- **Impacto:** Evita respostas enganosas de "sucesso" para IDs inexistentes.

### RN-09 — Filtros são cumulativos (AND)
- **Regra:** Os filtros `status`, `genre` e `search` são combinados com `AND`. Todos os critérios fornecidos devem ser satisfeitos simultaneamente.
- **Contexto:** Endpoint `GET /movies`.
- **Impacto:** `?status=pending&genre=Terror` retorna somente filmes que são pendentes E têm Terror nos gêneros.

### RN-10 — Busca por título é case-insensitive e parcial
- **Regra:** O filtro `search` usa `ILIKE %termo%`, buscando filmes cujo título contenha o termo em qualquer posição, sem distinção de maiúsculas/minúsculas.
- **Contexto:** Endpoint `GET /movies`, parâmetro `?search=`.
- **Impacto:** "harry" encontra "Harry Potter e a Pedra Filosofal".

### RN-11 — Filtro de gênero usa containment
- **Regra:** O filtro `genre` verifica se o array `genres` do filme contém o valor exato fornecido (`array_contains`). É case-sensitive e requer correspondência exata da string.
- **Contexto:** Endpoint `GET /movies`, parâmetro `?genre=`.
- **Impacto:** `?genre=Terror` encontra filmes que têm exatamente "Terror" no array. "terror" (minúsculo) não retornaria nada.

### RN-12 — Estatísticas calculadas em memória
- **Regra:** O endpoint de stats carrega todos os filmes do banco e calcula totais e contagens de gênero em memória (JavaScript), sem usar `GROUP BY` ou `COUNT` SQL.
- **Contexto:** Endpoint `GET /movies/stats`.
- **Impacto:** Funciona corretamente, mas não escala bem para grandes volumes (ver seção 6).

### RN-13 — Gêneros são strings livres, sem normalização
- **Regra:** Não existe uma entidade "gênero" separada. Gêneros são strings arbitrárias armazenadas diretamente no array do filme. Não há validação de vocabulário controlado.
- **Contexto:** Todo o sistema.
- **Impacto:** "Terror", "terror", "TERROR" seriam três gêneros distintos. A consistência é responsabilidade do cliente.

### RN-14 — Seed automático na inicialização
- **Regra:** Quando o servidor inicia, verifica se a tabela `movies` está vazia. Se estiver, insere 35 filmes pré-definidos com `status = 'pending'`.
- **Contexto:** Startup do servidor (`src/seed.ts`).
- **Impacto:** Garante que ambientes novos (ex.: produção no primeiro deploy) comecem populados sem intervenção manual.

### RN-15 — Ordenação da listagem por data de criação
- **Regra:** A listagem retorna filmes ordenados por `created_at` ASC (mais antigos primeiro).
- **Contexto:** Endpoint `GET /movies`.
- **Impacto:** A ordem de inserção é preservada na exibição.

---

## 3. CASOS DE USO

### Domínio: Filmes

---

**UC-01 — Listar Filmes**

- **Descrição:** Retorna todos os filmes da fila, com suporte a filtros opcionais.
- **Entrada:** Query params opcionais: `status` (enum), `genre` (string), `search` (string)
- **Processo:**
  1. Valida os query params contra schema Zod
  2. Constrói query dinâmica com os filtros fornecidos (AND)
  3. Ordena por `created_at` ASC
  4. Serializa `createdAt` como ISO 8601
- **Saída:** `200 OK` — array de objetos `Movie`; array vazio se nenhum resultado

---

**UC-02 — Criar Filme**

- **Descrição:** Adiciona um novo filme à fila.
- **Entrada:** Body JSON: `title` (obrigatório), `genres` (obrigatório, array), `status` (opcional, default `pending`)
- **Processo:**
  1. Valida o body contra schema Zod
  2. Insere no banco com `status` padrão `pending` se omitido
  3. Retorna o registro criado com `id` e `created_at` gerados
- **Saída:** `201 Created` — objeto `Movie` completo

---

**UC-03 — Sortear Filme Aleatório**

- **Descrição:** Sugere um filme pendente aleatório para ser assistido.
- **Entrada:** Nenhuma
- **Processo:**
  1. Busca todos os filmes com `status = 'pending'`
  2. Se a lista estiver vazia, retorna erro
  3. Seleciona um índice aleatório com `Math.random()`
  4. Retorna o filme selecionado **sem alterar o banco**
- **Saída:** `200 OK` — objeto `Movie`; `404 Not Found` se não houver pendentes

---

**UC-04 — Obter Estatísticas**

- **Descrição:** Retorna um resumo quantitativo da fila de filmes.
- **Entrada:** Nenhuma
- **Processo:**
  1. Carrega todos os filmes do banco
  2. Calcula `total`, `pending`, `watched`, `next` por contagem
  3. Calcula frequência de cada gênero (contagem de ocorrências no array `genres`)
  4. Ordena gêneros por contagem decrescente
- **Saída:** `200 OK` — objeto `MovieStats` com totais e array `genres`

---

**UC-05 — Obter Filme por ID**

- **Descrição:** Retorna os dados completos de um único filme.
- **Entrada:** Path param `id` (inteiro)
- **Processo:**
  1. Valida o `id` como inteiro
  2. Busca no banco por PK
  3. Retorna 404 se não encontrado
- **Saída:** `200 OK` — objeto `Movie`; `404 Not Found`

---

**UC-06 — Atualizar Filme**

- **Descrição:** Altera parcialmente os dados de um filme (título, gêneros ou status).
- **Entrada:** Path param `id`; body JSON com qualquer subconjunto de `{ title, genres, status }`
- **Processo:**
  1. Valida `id` e body separadamente via Zod
  2. Constrói objeto de atualização apenas com campos presentes
  3. Executa UPDATE com RETURNING
  4. Retorna 404 se o `id` não existir
- **Saída:** `200 OK` — objeto `Movie` atualizado; `404 Not Found`

---

**UC-07 — Deletar Filme**

- **Descrição:** Remove permanentemente um filme da fila.
- **Entrada:** Path param `id` (inteiro)
- **Processo:**
  1. Valida o `id`
  2. Executa DELETE com RETURNING para detectar inexistência
  3. Retorna 404 se o `id` não existir
- **Saída:** `204 No Content`; `404 Not Found`

---

## 4. FLUXOS DE EXECUÇÃO

### Fluxo A — Listar filmes com filtros

```
1. Cliente envia GET /api/movies?status=pending&genre=Terror&search=harry
2. Express roteia para o handler de GET /movies
3. Zod valida os query params (safeParse)
   → Se inválidos: retorna 400 com { error: "Invalid query parameters" }
4. Drizzle inicia query dinâmica: SELECT * FROM movies
5. Para cada filtro presente:
   - status → WHERE status = 'pending'
   - genre  → WHERE genres @> ARRAY['Terror']
   - search → WHERE title ILIKE '%harry%'
6. Todos os filtros são combinados com AND
7. Query executa com ORDER BY created_at ASC
8. Resultado serializado: createdAt convertido para ISO 8601
9. Retorna array JSON com 200 OK
```

---

### Fluxo B — Sortear filme

```
1. Cliente envia POST /api/movies/draw (sem body)
2. Drizzle executa: SELECT * FROM movies WHERE status = 'pending'
3. Se array vazio:
   → Retorna 404 com { error: "No pending movies to draw" }
4. Gera índice aleatório: Math.floor(Math.random() * pending.length)
5. Seleciona o filme no índice
6. NÃO executa UPDATE — nenhuma escrita no banco
7. Serializa createdAt para ISO 8601
8. Retorna o filme com 200 OK
```

---

### Fluxo C — Marcar filme como assistido

```
1. Cliente envia PATCH /api/movies/42 com body { "status": "watched" }
2. Zod valida path param id = 42 (deve ser inteiro)
3. Zod valida body { status: "watched" } (campo válido do enum)
4. Constrói objeto de atualização: { status: "watched" }
5. Drizzle executa: UPDATE movies SET status='watched' WHERE id=42 RETURNING *
6. Se nenhuma linha retornada (id inexistente):
   → Retorna 404 com { error: "Movie not found" }
7. Serializa createdAt para ISO 8601
8. Retorna filme atualizado com 200 OK
```

---

### Fluxo D — Seed automático no startup

```
1. Servidor inicia (src/index.ts)
2. Antes de abrir a porta, chama seedIfEmpty()
3. Executa: SELECT count(*)::int FROM movies
4. Se count > 0:
   → Loga "already has movies, skipping seed"
   → Retorna sem inserir nada
5. Se count = 0:
   → Loga "Seeding initial movies..."
   → Executa INSERT com 35 filmes pré-definidos (status='pending')
   → Loga "Seeded initial movies successfully"
6. Servidor abre a porta e começa a aceitar requisições
```

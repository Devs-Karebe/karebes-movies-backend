# 📖 Guia de Uso da API Movies

## 🚀 Inicialização

A API está disponível em: `http://localhost:8000/devs-karebe/v1/api`

### Pré-requisitos
- PostgreSQL rodando em `localhost:5432`
- Banco de dados `karebes_movies_db` criado
- Java 21+
- Maven 3.6+

### Para iniciar a aplicação
```bash
./mvnw spring-boot:run
```

A aplicação irá:
1. Conectar ao PostgreSQL
2. Executar as migrations Flyway (V1, V2)
3. Popular o banco com 40 filmes automaticamente
4. Iniciar o servidor na porta 8080

---

## 🎬 Endpoints da API

### 1. Criar Filme
```http
POST /movies
Content-Type: application/json

{
  "title": "Novo Filme",
  "genres": ["Ação", "Aventura"],
  "status": "pending"  // Opcional - default é "pending"
}
```

**Status possíveis:** `pending`, `watched`, `next`

**Resposta (201 Created):**
```json
{
  "message": "Filme cadastrado com sucesso",
  "data": {
    "title": "Novo Filme",
    "genres": ["Ação", "Aventura"],
    "status": "pending"
  },
  "timestamp": "2026-05-03T09:30:00"
}
```

---

### 2. Listar Filmes (com filtros)
```http
GET /movies?status=pending&genre=Ação&search=Harry
```

**Parâmetros opcionais:**
- `status`: Filtra por status (`pending`, `watched`, `next`)
- `genre`: Filtra por gênero exato (case-sensitive)
- `search`: Busca parcial no título (case-insensitive)

**Resposta (200 OK):**
```json
{
  "message": "Movies retrieved successfully",
  "data": [
    {
      "id": 1,
      "title": "Harry Potter e a Pedra Filosofal",
      "genres": ["Infantil", "Fantasia"],
      "status": "pending",
      "createdAt": "2026-05-03T09:00:00",
      "updatedAt": "2026-05-03T09:00:00"
    }
  ],
  "timestamp": "2026-05-03T09:30:00"
}
```

**Ordenação:** Sempre por `createdAt` ASC (mais antigos primeiro)

---

### 3. Buscar Filme por ID
```http
GET /movies/42
```

**Resposta (200 OK):**
```json
{
  "message": "Movie retrieved successfully",
  "data": {
    "id": 42,
    "title": "O Jogo da Imitação",
    "genres": ["Thriller", "Comédia"],
    "status": "pending",
    "createdAt": "2026-05-03T09:00:00",
    "updatedAt": "2026-05-03T09:00:00"
  },
  "timestamp": "2026-05-03T09:30:00"
}
```

**Erro (404 Not Found):**
```json
{
  "message": "Movie with id 999 not found",
  "data": null,
  "timestamp": "2026-05-03T09:30:00"
}
```

---

### 4. Sortear Filme Aleatório
```http
POST /movies/draw
```

**Comportamento:**
- Apenas filmes com status `pending` participam
- **Não altera** o status do filme sorteado
- Mesmo filme pode ser sorteado múltiplas vezes
- Se não houver filmes pendentes, retorna 404

**Resposta (200 OK):**
```json
{
  "message": "Random movie selected",
  "data": {
    "id": 15,
    "title": "A Origem",
    "genres": ["Ficção", "Ação"],
    "status": "pending",
    "createdAt": "2026-05-03T09:00:00",
    "updatedAt": "2026-05-03T09:00:00"
  },
  "timestamp": "2026-05-03T09:30:00"
}
```

**Erro (404 Not Found):**
```json
{
  "message": "No pending movies available for draw",
  "data": null,
  "timestamp": "2026-05-03T09:30:00"
}
```

---

### 5. Atualizar Filme (PATCH)
```http
PATCH /movies/42
Content-Type: application/json

{
  "status": "watched"  // Apenas campos presentes serão atualizados
}
```

**Campos aceitos (todos opcionais):**
- `title`: Novo título (valida duplicatas)
- `genres`: Nova lista de gêneros
- `status`: Novo status

**Resposta (200 OK):**
```json
{
  "message": "Movie updated successfully",
  "data": {
    "id": 42,
    "title": "O Jogo da Imitação",
    "genres": ["Thriller", "Comédia"],
    "status": "watched",
    "createdAt": "2026-05-03T09:00:00",
    "updatedAt": "2026-05-03T09:30:00"
  },
  "timestamp": "2026-05-03T09:30:00"
}
```

---

### 6. Excluir Filme
```http
DELETE /movies/42
```

**Resposta (204 No Content):**
```json
// Corpo vazio, status 204
```

**Erro (404 Not Found):**
```json
{
  "message": "Movie with id 999 not found",
  "data": null,
  "timestamp": "2026-05-03T09:30:00"
}
```

---

### 7. Estatísticas
```http
GET /movies/stats
```

**Resposta (200 OK):**
```json
{
  "message": "Statistics retrieved successfully",
  "data": {
    "total": 40,
    "pending": 35,
    "watched": 3,
    "next": 2,
    "genres": [
      {"genre": "Infantil", "count": 8},
      {"genre": "Terror", "count": 7},
      {"genre": "Comédia", "count": 6},
      {"genre": "Ação", "count": 5},
      {"genre": "Fantasia", "count": 4}
    ]
  },
  "timestamp": "2026-05-03T09:30:00"
}
```

---

## 🔍 Exemplos de Uso

### Fluxo Típico: Assistir um Filme

1. **Listar filmes pendentes:**
```bash
curl "http://localhost:8080/devs-karebe/v1/api/movies?status=pending"
```

2. **Sortear um filme:**
```bash
curl -X POST "http://localhost:8080/devs-karebe/v1/api/movies/draw"
```

3. **Marcar como assistido:**
```bash
curl -X PATCH "http://localhost:8080/devs-karebe/v1/api/movies/15" \
  -H "Content-Type: application/json" \
  -d '{"status": "watched"}'
```

4. **Ver estatísticas:**
```bash
curl "http://localhost:8080/devs-karebe/v1/api/movies/stats"
```

### Busca Avançada

**Filmes de Terror pendentes:**
```bash
curl "http://localhost:8080/devs-karebe/v1/api/movies?status=pending&genre=Terror"
```

**Buscar filmes com "Harry" no título:**
```bash
curl "http://localhost:8080/devs-karebe/v1/api/movies?search=Harry"
```

**Filmes de Ação que contenham "Guerra":**
```bash
curl "http://localhost:8080/devs-karebe/v1/api/movies?genre=Ação&search=Guerra"
```

---

## ⚠️ Regras de Negócio Importantes

### ✅ O que funciona automaticamente:
- **Status padrão:** Filmes criados sem status recebem `pending`
- **Seed inicial:** 40 filmes são inseridos automaticamente no primeiro startup
- **Ordenação:** Listagem sempre ordenada por data de criação
- **Case-insensitive:** Busca por título ignora maiúsculas/minúsculas

### ⚠️ O que precisa atenção:
- **Gêneros são case-sensitive:** `Terror` ≠ `terror`
- **Sorteio não altera status:** Filme sorteado continua `pending`
- **Validação de títulos:** Não permite títulos duplicados
- **PATCH parcial:** Apenas campos presentes no body são atualizados

### 🚫 Erros Comuns:
- **404:** Filme não encontrado ou não há filmes pendentes para sorteio
- **409:** Tentativa de criar filme com título duplicado
- **400:** Campos inválidos na validação

---

## 🛠️ Testes Rápidos

### Usando curl:

```bash
# Criar filme
curl -X POST "http://localhost:8080/devs-karebe/v1/api/movies" \
  -H "Content-Type: application/json" \
  -d '{"title":"Teste","genres":["Drama"]}'

# Listar todos
curl "http://localhost:8080/devs-karebe/v1/api/movies"

# Sortear
curl -X POST "http://localhost:8080/devs-karebe/v1/api/movies/draw"

# Estatísticas
curl "http://localhost:8080/devs-karebe/v1/api/movies/stats"
```

### Usando Postman/Insomnia:
1. Importe a collection (se disponível)
2. Configure a base URL: `http://localhost:8080/devs-karebe/v1/api`
3. Use os exemplos acima para cada endpoint

---

## 📝 Dados Iniciais

A aplicação inicia com 40 filmes pré-cadastrados, incluindo:
- **Série Harry Potter** (9 filmes)
- **Filmes da Disney/Pixar** (8 filmes)
- **Terror e Suspense** (10 filmes)
- **Ficção Científica** (6 filmes)
- **Outros gêneros** (7 filmes)

Todos iniciam com status `pending`, exceto 3 filmes marcados como `watched` para demonstração.

---

## 🔧 Troubleshooting

### Aplicação não inicia:
- Verifique se PostgreSQL está rodando na porta 5432
- Confirme se o banco `karebes_movies_db` existe
- Verifique credenciais em `application.properties`

### Erro 404 em endpoints:
- Confirme o contexto: `/devs-karebe/v1/api`
- Verifique se o endpoint está correto

### Erro de validação:
- Verifique o corpo da requisição JSON
- Confirme os campos obrigatórios
- Valide os valores dos enums (`pending`, `watched`, `next`)

---

## 📚 Documentação Adicional

- **Código fonte:** Verifique os comentários nos arquivos Java
- **Database:** Verifique `V1__create-table-movies.sql` e `V2__seed-movies.sql`
- **Configuração:** `application.properties` para ajustes de ambiente

---

**API desenvolvida com Java 21, Spring Boot 3.x, PostgreSQL e seguindo as melhores práticas de Clean Architecture e SOLID.** 🚀

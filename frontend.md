# Frontend API Documentation - Movie Roulette System

Este documento descreve como o frontend deve interagir com a API do sistema Movie Roulette.

## Base URL

```
http://localhost:8080
```

## Formato de Resposta

Todas as respostas da API seguem o formato padrão:

```json
{
  "message": "string",
  "data": "any",
  "timestamp": "2024-01-01T12:00:00"
}
```

- `message`: Mensagem descritiva da operação
- `data`: Payload com os dados retornados
- `timestamp`: Data/hora da resposta (ISO 8601)

## Autenticação

Atualmente a API não requer autenticação.

## Endpoints

### 1. Listar Filmes

**GET** `/movies`

Retorna todos os filmes com suporte a filtros opcionais.

#### Query Parameters (opcionais):
- `status`: Status do filme (`pending`, `watched`, `next`)
- `genre`: Gênero específico (case-sensitive)
- `search`: Busca por título (case-insensitive, parcial)

#### Exemplos:
```bash
# Listar todos os filmes
GET /movies

# Filtrar por status
GET /movies?status=pending

# Filtrar por gênero
GET /movies?genre=Terror

# Buscar por título
GET /movies?search=harry

# Combinar filtros (AND)
GET /movies?status=pending&genre=Terror&search=night
```

#### Resposta:
```json
{
  "message": "Movies retrieved successfully",
  "data": [
    {
      "id": 1,
      "title": "Harry Potter e a Pedra Filosofal",
      "genres": ["Fantasia", "Aventura"],
      "status": "pending",
      "createdAt": "2024-01-01T12:00:00",
      "updatedAt": "2024-01-01T12:00:00"
    }
  ],
  "timestamp": "2024-01-01T12:00:00"
}
```

---

### 2. Criar Filme

**POST** `/movies`

Adiciona um novo filme à fila.

#### Request Body:
```json
{
  "title": "O Senhor dos Anéis",
  "genres": ["Fantasia", "Aventura"],
  "status": "pending" // opcional, default é "pending"
}
```

#### Validação:
- `title`: Obrigatório, máximo 255 caracteres
- `genres`: Obrigatório, array com pelo menos um gênero
- `status`: Opcional, deve ser um dos valores: `pending`, `watched`, `next`

#### Resposta (201 Created):
```json
{
  "message": "Filme cadastrado com sucesso",
  "data": {
    "id": 42,
    "title": "O Senhor dos Anéis",
    "genres": ["Fantasia", "Aventura"],
    "status": "pending",
    "createdAt": "2024-01-01T12:00:00",
    "updatedAt": "2024-01-01T12:00:00"
  },
  "timestamp": "2024-01-01T12:00:00"
}
```

---

### 3. Obter Filme por ID

**GET** `/movies/{id}`

Retorna os dados completos de um filme específico.

#### Path Parameters:
- `id`: ID do filme (número)

#### Resposta:
```json
{
  "message": "Movie retrieved successfully",
  "data": {
    "id": 42,
    "title": "O Senhor dos Anéis",
    "genres": ["Fantasia", "Aventura"],
    "status": "pending",
    "createdAt": "2024-01-01T12:00:00",
    "updatedAt": "2024-01-01T12:00:00"
  },
  "timestamp": "2024-01-01T12:00:00"
}
```

#### Erro (404 Not Found):
```json
{
  "message": "Movie not found",
  "data": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

---

### 4. Sortear Filme Aleatório

**POST** `/movies/draw`

Sugere um filme pendente aleatório para assistir.

#### Request Body:
Vazio

#### Resposta:
```json
{
  "message": "Random movie selected",
  "data": {
    "id": 15,
    "title": "O Iluminado",
    "genres": ["Terror", "Suspense"],
    "status": "pending",
    "createdAt": "2024-01-01T12:00:00",
    "updatedAt": "2024-01-01T12:00:00"
  },
  "timestamp": "2024-01-01T12:00:00"
}
```

#### Erro (404 Not Found):
```json
{
  "message": "No pending movies to draw",
  "data": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

**Importante**: O sorteio NÃO altera o status do filme. O mesmo filme pode ser sorteado múltiplas vezes.

---

### 5. Atualizar Filme (Parcial)

**PATCH** `/movies/{id}`

Atualiza parcialmente os dados de um filme.

#### Path Parameters:
- `id`: ID do filme (número)

#### Request Body:
Envie apenas os campos que deseja atualizar:

```json
{
  "title": "Novo Título do Filme", // opcional
  "genres": ["Drama", "Comédia"],  // opcional
  "status": "watched"              // opcional
}
```

#### Validação:
- `title`: Máximo 255 caracteres
- `status`: Deve ser um dos valores: `pending`, `watched`, `next`

#### Resposta:
```json
{
  "message": "Movie updated successfully",
  "data": {
    "id": 42,
    "title": "Novo Título do Filme",
    "genres": ["Drama", "Comédia"],
    "status": "watched",
    "createdAt": "2024-01-01T12:00:00",
    "updatedAt": "2024-01-01T12:30:00"
  },
  "timestamp": "2024-01-01T12:30:00"
}
```

---

### 6. Deletar Filme

**DELETE** `/movies/{id}`

Remove permanentemente um filme da fila.

#### Path Parameters:
- `id`: ID do filme (número)

#### Resposta (204 No Content):
Sem corpo de resposta

#### Erro (404 Not Found):
```json
{
  "message": "Movie not found",
  "data": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

---

### 7. Obter Estatísticas

**GET** `/movies/stats`

Retorna um resumo quantitativo da fila de filmes.

#### Resposta:
```json
{
  "message": "Statistics retrieved successfully",
  "data": {
    "total": 50,
    "pending": 35,
    "watched": 12,
    "next": 3,
    "genres": [
      {
        "genre": "Terror",
        "count": 8
      },
      {
        "genre": "Comédia",
        "count": 6
      },
      {
        "genre": "Drama",
        "count": 5
      }
    ]
  },
  "timestamp": "2024-01-01T12:00:00"
}
```

---

## Status de Filmes

O sistema possui três status possíveis:

- **`pending`**: Filme aguardando ser sorteado ou assistido
- **`watched`**: Filme marcado como assistido pelo usuário
- **`next`**: Status legado (sem uso ativo no fluxo atual)

## Regras de Negócio Importantes

1. **Sorteio**: Apenas filmes com status `pending` são considerados no sorteio
2. **Atualização**: Use PATCH para atualizações parciais (apenas os campos enviados são alterados)
3. **Busca**: O parâmetro `search` busca por título de forma case-insensitive e parcial
4. **Gêneros**: O filtro `genre` é case-sensitive e requer correspondência exata
5. **Ordenação**: A listagem retorna filmes ordenados por `createdAt` (mais antigos primeiro)

## Exemplos de Uso no Frontend

### React + Axios

```javascript
import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080',
});

// Listar filmes pendentes
const getPendingMovies = async () => {
  try {
    const response = await api.get('/movies?status=pending');
    return response.data.data;
  } catch (error) {
    console.error('Error fetching movies:', error);
    throw error;
  }
};

// Criar novo filme
const createMovie = async (movieData) => {
  try {
    const response = await api.post('/movies', movieData);
    return response.data.data;
  } catch (error) {
    console.error('Error creating movie:', error);
    throw error;
  }
};

// Sortear filme aleatório
const drawRandomMovie = async () => {
  try {
    const response = await api.post('/movies/draw');
    return response.data.data;
  } catch (error) {
    if (error.response?.status === 404) {
      throw new Error('Não há filmes pendentes para sortear');
    }
    console.error('Error drawing movie:', error);
    throw error;
  }
};

// Marcar filme como assistido
const markAsWatched = async (movieId) => {
  try {
    const response = await api.patch(`/movies/${movieId}`, {
      status: 'watched'
    });
    return response.data.data;
  } catch (error) {
    console.error('Error updating movie:', error);
    throw error;
  }
};

// Obter estatísticas
const getStats = async () => {
  try {
    const response = await api.get('/movies/stats');
    return response.data.data;
  } catch (error) {
    console.error('Error fetching stats:', error);
    throw error;
  }
};
```

### Tratamento de Erros

```javascript
const handleApiError = (error) => {
  if (error.response) {
    // Erro da API
    const { status, data } = error.response;
    
    switch (status) {
      case 400:
        return 'Dados inválidos. Verifique os campos enviados.';
      case 404:
        return data.message || 'Recurso não encontrado.';
      case 422:
        return 'Erro de validação nos dados enviados.';
      default:
        return 'Erro no servidor. Tente novamente mais tarde.';
    }
  } else if (error.request) {
    // Erro de conexão
    return 'Erro de conexão. Verifique sua internet.';
  } else {
    // Erro desconhecido
    return 'Ocorreu um erro inesperado.';
  }
};
```

## Boas Práticas

1. **Carregamento**: Mostre indicadores de carregamento durante requisições
2. **Cache**: Considere cachear dados que mudam com pouca frequência (ex: estatísticas)
3. **Validação**: Valide dados no frontend antes de enviar para a API
4. **Tratamento de Erros**: Implemente tratamento amigável de erros para o usuário
5. **Atualização em Tempo Real**: Após operações de escrita (POST/PATCH/DELETE), atualize a UI localmente antes de buscar novos dados

## Estrutura de Dados

### Movie (Filme)
```typescript
interface Movie {
  id: number;
  title: string;
  genres: string[];
  status: 'pending' | 'watched' | 'next';
  createdAt: string; // ISO 8601
  updatedAt: string; // ISO 8601
}
```

### MovieStats (Estatísticas)
```typescript
interface MovieStats {
  total: number;
  pending: number;
  watched: number;
  next: number;
  genres: Array<{
    genre: string;
    count: number;
  }>;
}
```

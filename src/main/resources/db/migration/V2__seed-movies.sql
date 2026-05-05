-- ================================
-- SEED COMPLETO MOVIES
-- ================================

-- Função auxiliar mental: padrão repetido
-- WITH m AS (INSERT ...) INSERT genres

-- 1
WITH m AS (
INSERT INTO movies (title, status) VALUES ('O Jogo da Imitação', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Thriller'), ('Comédia')) AS t(g);

-- 2
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Harry Potter e a Pedra Filosofal', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Fantasia')) AS t(g);

-- 3
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Harry Potter e a Câmara Secreta', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Fantasia')) AS t(g);

-- 4
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Harry Potter e o Prisioneiro de Azkaban', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Fantasia')) AS t(g);

-- 5
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Harry Potter e o Cálice de Fogo', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Fantasia')) AS t(g);

-- 6
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Harry Potter e a Ordem da Fênix', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Fantasia')) AS t(g);

-- 7
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Harry Potter e o Enigma do Príncipe', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Fantasia')) AS t(g);

-- 8
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Harry Potter e as Relíquias da Morte: Parte 1', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Fantasia')) AS t(g);

-- 9
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Harry Potter e as Relíquias da Morte: Parte 2', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Fantasia')) AS t(g);

-- 10
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Lar das Crianças Peculiares', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Fantasia'), ('Aventura')) AS t(g);

-- 11
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Frankenstein (2025)', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Terror'), ('Ficção')) AS t(g);

-- 12
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Drácula: Uma História de Amor Eterno', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Terror'), ('Fantasia')) AS t(g);

-- 13
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Meia Irmã Feia', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Terror'), ('Drama')) AS t(g);

-- 14
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Guerreiras do Kpop', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Musical'), ('Ação')) AS t(g);

-- 15
WITH m AS (
INSERT INTO movies (title, status) VALUES ('A Origem', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Ficção'), ('Ação')) AS t(g);

-- 16
WITH m AS (
INSERT INTO movies (title, status) VALUES ('O Fabuloso Destino de Amélie Poulain', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Comédia'), ('Romance')) AS t(g);

-- 17
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Menu', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Terror'), ('Comédia')) AS t(g);

-- 18
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Força G', 'watched') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Aventura')) AS t(g);

-- 19
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Vida de Inseto', 'watched') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Comédia')) AS t(g);

-- 20
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Monstros S.A.', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Comédia'), ('Aventura')) AS t(g);

-- 21
WITH m AS (
INSERT INTO movies (title, status) VALUES ('UP: Altas Aventuras', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Aventura')) AS t(g);

-- 22
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Barbie', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Comédia'), ('Fantasia')) AS t(g);

-- 23
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Os Vampiros que se Mordam', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Comédia')) AS t(g);

-- 24
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Invasores: Nenhum Sistema Está a Salvo', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Suspense'), ('Ficção')) AS t(g);

-- 25
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Parasita', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Thriller'), ('Comédia')) AS t(g);

-- 26
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Happiness', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Comédia'), ('Drama')) AS t(g);

-- 27
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Sunshine: Alerta Solar', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Ficção Científica'), ('Thriller')) AS t(g);

-- 28
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Hellraiser: Fogo Maldito', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Terror'), ('Mistério')) AS t(g);

-- 29
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Abraham Lincoln: Caçador de Vampiros', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Terror'), ('Ação')) AS t(g);

-- 30
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Weapons', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Horror'), ('Mystery')) AS t(g);

-- 31
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Bring Her Back', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Horror'), ('Mystery')) AS t(g);

-- 32
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Histórias de Além-Túmulo', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Horror')) AS t(g);

-- 33
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Efeito Flashback', 'watched') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Drama'), ('Mystery')) AS t(g);

-- 34
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Drive', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Ação'), ('Drama')) AS t(g);

-- 35
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Hotel Transilvânia', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Infantil'), ('Comédia')) AS t(g);

-- 36
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Tróia', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Ação'), ('Guerra')) AS t(g);

-- 37
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Laranja Mecânica', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Ficção Científica'), ('Drama'), ('Crime')) AS t(g);

-- 38
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Hereditário', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Terror'), ('Mistério')) AS t(g);

-- 39
WITH m AS (
INSERT INTO movies (title, status) VALUES ('Universidade Monstro', 'pending') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Comédia'), ('Aventura')) AS t(g);

-- 40
WITH m AS (
INSERT INTO movies (title, status) VALUES ('A Lenda de Aang: O Último Mestre do Ar', 'watched') RETURNING id
    )
INSERT INTO movie_genres (movie_id, genre)
SELECT id, g FROM m, (VALUES ('Ação'), ('Aventura')) AS t(g);
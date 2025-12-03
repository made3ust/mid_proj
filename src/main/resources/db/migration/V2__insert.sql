DROP TABLE IF EXISTS book_authors CASCADE;
DROP TABLE IF EXISTS books CASCADE;
DROP TABLE IF EXISTS authors CASCADE;
DROP TABLE IF EXISTS genres CASCADE;

DROP TABLE IF EXISTS t_book_authors CASCADE;
DROP TABLE IF EXISTS t_books CASCADE;
DROP TABLE IF EXISTS t_authors CASCADE;
DROP TABLE IF EXISTS t_genres CASCADE;

CREATE TABLE genres (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(255)
);

CREATE TABLE authors (
                         id BIGSERIAL PRIMARY KEY,
                         full_name VARCHAR(255)
);

CREATE TABLE books (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(255),
                       pages INTEGER NOT NULL,
                       genre_id BIGINT,
                       CONSTRAINT fk_books_genre FOREIGN KEY (genre_id) REFERENCES genres(id)
);

CREATE TABLE book_authors (
                              book_id BIGINT NOT NULL,
                              author_id BIGINT NOT NULL,
                              CONSTRAINT pk_book_authors PRIMARY KEY (book_id, author_id),
                              CONSTRAINT fk_book_authors_book FOREIGN KEY (book_id) REFERENCES books(id),
                              CONSTRAINT fk_book_authors_author FOREIGN KEY (author_id) REFERENCES authors(id)
);

INSERT INTO genres (name) VALUES
                              ('Fantasy'),
                              ('Science Fiction'),
                              ('Classic Literature'),
                              ('Detective');

INSERT INTO authors (full_name) VALUES
                                    ('J.K. Rowling'),
                                    ('Isaac Asimov'),
                                    ('Leo Tolstoy'),
                                    ('Agatha Christie');

INSERT INTO books (title, pages, genre_id) VALUES
                                               ('Harry Potter and the Philosophers Stone', 223, 1),
                                               ('Foundation', 255, 2),
                                               ('War and Peace', 1225, 3),
                                               ('Murder on the Orient Express', 256, 4);

INSERT INTO book_authors (book_id, author_id) VALUES
                                                  (1, 1),
                                                  (2, 2),
                                                  (3, 3),
                                                  (4, 4);
DROP TABLE IF EXISTS t_books;
DROP TABLE IF EXISTS t_authors;
DROP TABLE IF EXISTS t_genres;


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
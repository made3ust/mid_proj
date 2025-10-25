package com.example.mid_books.mapper;

import com.example.mid_books.dto.BookDto;
import com.example.mid_books.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {GenreMapper.class, AuthorMapper.class})
public interface BookMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "title", target = "title")
    @Mapping(source = "pages", target = "pages")
    @Mapping(source = "genre", target = "genre")
    @Mapping(source = "authors", target = "authors")
    BookDto toDto(Book book);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "title", target = "title")
    @Mapping(source = "pages", target = "pages")
    @Mapping(source = "genre", target = "genre")
    @Mapping(source = "authors", target = "authors")
    Book toEntity(BookDto bookDto);

    List<BookDto> toDtoList(List<Book> books);
}
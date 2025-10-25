package com.example.mid_books.mapper;

import com.example.mid_books.dto.AuthorDto;
import com.example.mid_books.model.Author;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "fullName", target = "fullName")
    AuthorDto toDto(Author author);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "fullName", target = "fullName")
    Author toEntity(AuthorDto authorDto);

    List<AuthorDto> toDtoList(List<Author> authorList);
}
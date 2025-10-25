package com.example.mid_books.mapper;

import com.example.mid_books.dto.GenreDto;
import com.example.mid_books.model.Genre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GenreMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    GenreDto toDto(Genre genre);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    Genre toEntity(GenreDto genreDto);

    List<GenreDto> toDtoList(List<Genre> genreList);
}
package com.example.mid_books.service.impl;

import com.example.mid_books.dto.AuthorDto;
import com.example.mid_books.mapper.AuthorMapper;
import com.example.mid_books.repository.AuthorRepository;
import com.example.mid_books.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    @Override
    public List<AuthorDto> getAll() {
        return authorMapper.toDtoList(authorRepository.findAll());
    }

    @Override
    public AuthorDto getById(Long id) {
        return authorMapper.toDto(authorRepository.findById(id).orElse(null));
    }

    @Override
    public void addAuthor(AuthorDto authorDto) {
        authorRepository.save(authorMapper.toEntity(authorDto));
    }

    @Override
    public boolean deleteAuthor(Long id) {
        if (!authorRepository.existsById(id)) {
            return false;
        }
        authorRepository.deleteById(id);
        return true;
    }
}
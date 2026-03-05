package org.example.library.service.impl;

import org.example.library.dto.BookDTO;
import org.example.library.exception.InvalidBookException;
import org.example.library.exception.ResourceNotFoundException;
import org.example.library.model.Book;
import org.example.library.repository.BookRepository;
import org.example.library.service.BookService;
import org.example.library.util.DTOMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repo;

    public BookServiceImpl(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    public BookDTO create(BookDTO dto) {
        if (dto.title == null || dto.title.isBlank()) throw new InvalidBookException("title is required");
        Book b = new Book(null, dto.title, dto.author, dto.isbn, dto.available);
        return DTOMapper.toDTO(repo.save(b));
    }

    @Override
    public BookDTO get(Long id) {
        Book b = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("book not found"));
        return DTOMapper.toDTO(b);
    }

    @Override
    public List<BookDTO> list() {
        return repo.findAll().stream().map(DTOMapper::toDTO).toList();
    }

    @Override
    public BookDTO update(Long id, BookDTO dto) {
        Book b = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("book not found"));
        if (dto.title != null && !dto.title.isBlank()) b.setTitle(dto.title);
        if (dto.author != null) b.setAuthor(dto.author);
        if (dto.isbn != null) b.setIsbn(dto.isbn);
        b.setAvailable(dto.available);
        return DTOMapper.toDTO(repo.save(b));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("book not found");
        repo.deleteById(id);
    }
}
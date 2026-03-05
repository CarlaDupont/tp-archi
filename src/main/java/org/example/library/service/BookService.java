package org.example.library.service;

import org.example.library.dto.BookDTO;

import java.util.List;

public interface BookService {
    BookDTO create(BookDTO dto);
    BookDTO get(Long id);
    List<BookDTO> list();
    BookDTO update(Long id, BookDTO dto);
    void delete(Long id);
}
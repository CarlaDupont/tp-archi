package org.example.library.controller;

import org.example.library.dto.BookDTO;
import org.example.library.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public BookDTO create(@RequestBody BookDTO dto) { return service.create(dto); }

    @GetMapping("/{id}")
    public BookDTO get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public List<BookDTO> list() { return service.list(); }

    @PutMapping("/{id}")
    public BookDTO update(@PathVariable Long id, @RequestBody BookDTO dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
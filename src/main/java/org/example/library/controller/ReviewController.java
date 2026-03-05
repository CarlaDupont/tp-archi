package org.example.library.controller;

import org.example.library.dto.ReviewDTO;
import org.example.library.service.ReviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    @PostMapping
    public ReviewDTO create(@RequestBody ReviewDTO dto) { return service.create(dto); }

    @GetMapping("/{id}")
    public ReviewDTO get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public List<ReviewDTO> list() { return service.list(); }
}
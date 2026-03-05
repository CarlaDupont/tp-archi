package org.example.library.service.impl;

import org.example.library.dto.ReviewDTO;
import org.example.library.exception.ResourceNotFoundException;
import org.example.library.model.Book;
import org.example.library.model.Review;
import org.example.library.model.User;
import org.example.library.repository.BookRepository;
import org.example.library.repository.ReviewRepository;
import org.example.library.repository.UserRepository;
import org.example.library.service.ReviewService;
import org.example.library.util.DTOMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;

    public ReviewServiceImpl(ReviewRepository reviewRepo, BookRepository bookRepo, UserRepository userRepo) {
        this.reviewRepo = reviewRepo;
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
    }

    @Override
    public ReviewDTO create(ReviewDTO dto) {
        Book book = bookRepo.findById(dto.bookId).orElseThrow(() -> new ResourceNotFoundException("book not found"));
        User user = userRepo.findById(dto.userId).orElseThrow(() -> new ResourceNotFoundException("user not found"));
        if (dto.rating < 1 || dto.rating > 5) throw new IllegalArgumentException("rating must be 1..5");

        Review r = new Review(null, book, user, dto.rating, dto.comment, LocalDateTime.now());
        return DTOMapper.toDTO(reviewRepo.save(r));
    }

    @Override
    public ReviewDTO get(Long id) {
        Review r = reviewRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("review not found"));
        return DTOMapper.toDTO(r);
    }

    @Override
    public List<ReviewDTO> list() {
        return reviewRepo.findAll().stream().map(DTOMapper::toDTO).toList();
    }
}
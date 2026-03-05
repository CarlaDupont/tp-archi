package org.example.library.service;

import org.example.library.dto.ReviewDTO;

import java.util.List;

public interface ReviewService {
    ReviewDTO create(ReviewDTO dto);
    ReviewDTO get(Long id);
    List<ReviewDTO> list();
}
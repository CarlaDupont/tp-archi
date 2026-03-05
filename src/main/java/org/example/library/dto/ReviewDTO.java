package org.example.library.dto;

import java.time.LocalDateTime;

public class ReviewDTO {
    public Long id;
    public Long bookId;
    public Long userId;
    public int rating;
    public String comment;
    public LocalDateTime createdAt;
}
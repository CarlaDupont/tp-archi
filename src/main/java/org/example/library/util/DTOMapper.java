package org.example.library.util;

import org.example.library.dto.*;
import org.example.library.model.*;

public class DTOMapper {

    public static BookDTO toDTO(Book b) {
        BookDTO dto = new BookDTO();
        dto.id = b.getId();
        dto.title = b.getTitle();
        dto.author = b.getAuthor();
        dto.isbn = b.getIsbn();
        dto.available = b.isAvailable();
        return dto;
    }

    public static UserDTO toDTO(User u) {
        UserDTO dto = new UserDTO();
        dto.id = u.getId();
        dto.name = u.getName();
        dto.email = u.getEmail();
        return dto;
    }

    public static LoanDTO toDTO(Loan l) {
        LoanDTO dto = new LoanDTO();
        dto.id = l.getId();
        dto.bookId = l.getBook().getId();
        dto.userId = l.getUser().getId();
        dto.loanDate = l.getLoanDate();
        dto.returnDate = l.getReturnDate();
        dto.fine = l.getFine();
        return dto;
    }

    public static ReviewDTO toDTO(Review r) {
        ReviewDTO dto = new ReviewDTO();
        dto.id = r.getId();
        dto.bookId = r.getBook().getId();
        dto.userId = r.getUser().getId();
        dto.rating = r.getRating();
        dto.comment = r.getComment();
        dto.createdAt = r.getCreatedAt();
        return dto;
    }
}
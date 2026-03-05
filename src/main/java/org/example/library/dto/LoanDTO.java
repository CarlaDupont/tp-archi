package org.example.library.dto;

import java.time.LocalDate;

public class LoanDTO {
    public Long id;
    public Long bookId;
    public Long userId;
    public LocalDate loanDate;
    public LocalDate returnDate;
    public double fine;
}
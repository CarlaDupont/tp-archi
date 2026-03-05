package org.example.library.service.impl;

import org.example.library.dto.LoanDTO;
import org.example.library.exception.ResourceNotFoundException;
import org.example.library.model.Book;
import org.example.library.model.Loan;
import org.example.library.model.User;
import org.example.library.repository.BookRepository;
import org.example.library.repository.LoanRepository;
import org.example.library.repository.UserRepository;
import org.example.library.service.LoanService;
import org.example.library.util.DTOMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;

    public LoanServiceImpl(LoanRepository loanRepo, BookRepository bookRepo, UserRepository userRepo) {
        this.loanRepo = loanRepo;
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
    }

    @Override
    public LoanDTO create(LoanDTO dto) {
        Book book = bookRepo.findById(dto.bookId).orElseThrow(() -> new ResourceNotFoundException("book not found"));
        User user = userRepo.findById(dto.userId).orElseThrow(() -> new ResourceNotFoundException("user not found"));
        if (!book.isAvailable()) throw new IllegalArgumentException("book not available");

        book.setAvailable(false);
        bookRepo.save(book);

        Loan loan = new Loan(null, book, user, LocalDate.now(), null, 0.0);
        return DTOMapper.toDTO(loanRepo.save(loan));
    }

    @Override
    public LoanDTO get(Long id) {
        Loan l = loanRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("loan not found"));
        return DTOMapper.toDTO(l);
    }

    @Override
    public List<LoanDTO> list() {
        return loanRepo.findAll().stream().map(DTOMapper::toDTO).toList();
    }

    @Override
    public LoanDTO returnLoan(Long id) {
        Loan loan = loanRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("loan not found"));
        if (loan.getReturnDate() != null) throw new IllegalArgumentException("already returned");

        LocalDate now = LocalDate.now();
        loan.setReturnDate(now);

        long days = ChronoUnit.DAYS.between(loan.getLoanDate(), now);
        double fine = days > 14 ? (days - 14) * 0.5 : 0.0;
        loan.setFine(fine);

        Book book = loan.getBook();
        book.setAvailable(true);
        bookRepo.save(book);

        return DTOMapper.toDTO(loanRepo.save(loan));
    }
}
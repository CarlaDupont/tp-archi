package org.example.library.service;

import org.example.library.dto.LoanDTO;

import java.util.List;

public interface LoanService {
    LoanDTO create(LoanDTO dto);
    LoanDTO get(Long id);
    List<LoanDTO> list();
    LoanDTO returnLoan(Long id);
}
package org.example.library.controller;

import org.example.library.dto.LoanDTO;
import org.example.library.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @PostMapping
    public LoanDTO create(@RequestBody LoanDTO dto) { return service.create(dto); }

    @GetMapping("/{id}")
    public LoanDTO get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public List<LoanDTO> list() { return service.list(); }

    @PostMapping("/{id}/return")
    public LoanDTO returnLoan(@PathVariable Long id) { return service.returnLoan(id); }
}
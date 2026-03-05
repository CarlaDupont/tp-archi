package org.example.solid.i.problem;

public interface Book {
    String getTitle();
    String getAuthor();

    void downloadPDF();
    void openEReader();

    void printBook();
    void bindBook();

    void registerLoan();
    void calculateFine();
}
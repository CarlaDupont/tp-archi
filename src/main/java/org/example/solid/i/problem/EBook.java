package org.example.solid.i.problem;

public class EBook implements Book {

    @Override
    public String getTitle() {
        return "EBook Title";
    }

    @Override
    public String getAuthor() {
        return "EBook Author";
    }

    @Override
    public void downloadPDF() {
        System.out.println("Downloading PDF...");
    }

    @Override
    public void openEReader() {
        System.out.println("Opening eReader...");
    }

    @Override
    public void printBook() {
        throw new UnsupportedOperationException("Cannot print eBook!");
    }

    @Override
    public void bindBook() {
        throw new UnsupportedOperationException("Cannot bind eBook!");
    }

    @Override
    public void registerLoan() {
        System.out.println("Registering loan for eBook...");
    }

    @Override
    public void calculateFine() {
        System.out.println("Calculating fine for eBook...");
    }
}
package org.example.solid.i.refactor;

public class EBook implements Titled, DigitalReadable, Loanable {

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
    public void registerLoan() {
        System.out.println("Registering loan for eBook...");
    }

    @Override
    public void calculateFine() {
        System.out.println("Calculating fine for eBook...");
    }
}
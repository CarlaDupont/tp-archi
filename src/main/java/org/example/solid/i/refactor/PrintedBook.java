package org.example.solid.i.refactor;

public class PrintedBook implements Titled, Printable, Bindable, Loanable {

    @Override
    public String getTitle() {
        return "Printed Book Title";
    }

    @Override
    public String getAuthor() {
        return "Printed Book Author";
    }

    @Override
    public void printBook() {
        System.out.println("Printing book...");
    }

    @Override
    public void bindBook() {
        System.out.println("Binding book...");
    }

    @Override
    public void registerLoan() {
        System.out.println("Registering loan for printed book...");
    }

    @Override
    public void calculateFine() {
        System.out.println("Calculating fine for printed book...");
    }
}
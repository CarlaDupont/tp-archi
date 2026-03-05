package org.example.solid.i.demo;

import org.example.solid.i.refactor.*;

public class IspDemo {

    public static void main(String[] args) {
        EBook ebook = new EBook();
        ebook.downloadPDF();
        ebook.openEReader();

        PrintedBook printed = new PrintedBook();
        printed.printBook();
        printed.bindBook();
    }
}
package com.example.library;

public class PrintedBook extends Book{

    private  int pages;

    public PrintedBook(String title, String author, int pages) {
        super(title, author);
        this.pages = pages;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Pages: "+pages);
    }

    @Override
    public void borrowRule() {
        System.out.println("Printed book can be borrowed for 14 days.");
    }
}

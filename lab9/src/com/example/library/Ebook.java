package com.example.library;

public class Ebook extends Book{

    private  double fileSizeMB;


    public Ebook(String title, String author, double fileSizeMB) {
        super(title, author);
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("File size: " + fileSizeMB + " MB");
    }

    @Override
    public void borrowRule() {
        System.out.println("Ebook can be borrowed for 7 days.");
    }
}

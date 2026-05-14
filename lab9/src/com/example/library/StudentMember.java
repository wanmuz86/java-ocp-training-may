package com.example.library;

public class StudentMember extends Member{
    public StudentMember(String name, String memberId) {
        super(name, memberId);
    }

    @Override
    public void borrowLimit() {
        System.out.println("Student member can borrow up to 3 books");
    }
}

package com.example.library;

public class StaffMember extends Member{
    public StaffMember(String name, String memberId) {
        super(name, memberId);
    }

    @Override
    public void borrowLimit() {
        System.out.println("Staff member can borrow up to 6 books");
    }
}

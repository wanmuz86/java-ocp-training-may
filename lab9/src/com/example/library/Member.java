package com.example.library;

public class Member {

    // The protected keyword in Java is an access modifier that makes a class member (method, variable, or constructor)
    // visible to its own package or its subclasses.
    protected String name;
    protected String memberId;

    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public  void displayMember(){
        System.out.println("Member name: "+name);
        System.out.println("Member ID: "+memberId);
    }

    public void  borrowLimit(){
        System.out.println("General member borrowing limit applies");
    }
}

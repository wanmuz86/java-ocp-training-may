package com.example.generics;

public class Utility {


    // Create a Generic Method

    // Use Generic T do define the method
    public static <T> void displayItem(T item){
        System.out.println("Item: "+item);
    }

    // Create method
    // We pass the variable box TO BE USED
    public static void printBox(Box<?> box){
        System.out.println(
                "Stored value: "
                +box.getItem() // USE - CALL THE METHOD getITEM
        );
    }
    public static void printNumber(Box<? extends Number>box){
        System.out.println(
                "Number: "
                +box.getItem()
        );
    }
}

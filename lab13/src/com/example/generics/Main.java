//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.example.generics;

import jdk.jshell.execution.Util;

public class Main {
    public static void main(String[] args) {

       // Create a Box that store String T-> String
        Box<String> messageBox = new Box<>();
        messageBox.setItem("Welcome to Java Generics");
        System.out.println(messageBox.getItem());

        // Create a Box that store Integer T-> Integer

        // If we remove <Integer> , it will become Object (Be careful )
        // An Integer is an Object, but an Object is an Integer
        Box<Integer> integerBox = new Box<>();
        integerBox.setItem(30);
        System.out.println(integerBox.getItem());

        // Box<int> cannot -> Needs to be a wrapper cannot use primitive types...

        Utility.displayItem("Java");
        Utility.displayItem(500);
        Utility.displayItem(99.9);

        // Call the wildcard method

        Utility.printBox(integerBox);
        Utility.printBox(messageBox);

        // Call the printNumber method
        Utility.printNumber(integerBox);

        // This is not working because of Upper Bounded Wildcard
        //Utility.printNumber(messageBox);

        Pair<String,String> info = new Pair("name","Muzaffar");
        System.out.println(info.getKey());
        System.out.println(info.getValue());

    }

}
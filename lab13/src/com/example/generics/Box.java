package com.example.generics;

// T here is Generic / Type Parameter
// The Type will be decided later
public class Box<T > {

    // Use Generic T do define the property
    private T item;

    // Use Generic T do define the method
    public T getItem(){
        return item;
    }

    public void setItem(T item){
        this.item = item;
    }


}

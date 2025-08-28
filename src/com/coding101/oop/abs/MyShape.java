package com.coding101.oop.abs;

/*
* OOP Abstraction
* */
public abstract class MyShape {
    protected String shapeTitle = "MyShape";
    public abstract void draw();

    protected void printShape() {
        System.out.println(shapeTitle);
    }
}

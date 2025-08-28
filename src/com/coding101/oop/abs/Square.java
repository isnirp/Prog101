package com.coding101.oop.abs;

public class Square extends MyShape {


    @Override
    public void draw() {
        this.shapeTitle = "Square";
        this.printShape();
        System.out.println("draw a SQUARE");
    }
}

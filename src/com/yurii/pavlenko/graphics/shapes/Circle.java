package com.yurii.pavlenko.graphics.shapes;

import com.yurii.pavlenko.graphics.Shape;

/**
 * Concrete implementation of a circular shape.
 */
public class Circle extends Shape {
    private double radius;

    /**
     * Constructor for Circle.
     * @param name Name passed to the Shape constructor.
     * @param radius The radius of the circle.
     */
    public Circle(String name, double radius) {
        super(name); // Call the parent constructor
        this.radius = radius;
    }

    /**
     * Calculates area using the formula: PI * radius^2
     */
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
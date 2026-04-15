package com.yurii.pavlenko.graphics;

/**
 * Abstract base for all geometric shapes.
 */
public abstract class Shape {
    public String name;

    /**
     * Constructor for the abstract shape.
     * @param name The identifying name of the shape.
     */
    public Shape(String name) {
        this.name = name;
    }

    /**
     * Abstract method to be implemented by specific shapes.
     * @return Calculated area as a double.
     */
    public abstract double area();
}
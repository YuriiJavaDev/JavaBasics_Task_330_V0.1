package com.yurii.pavlenko.app;

import com.yurii.pavlenko.graphics.shapes.Circle;

/**
 * Entry point for demonstrating area calculation in the graphics editor.
 */
public class GeometryLauncherApp {

    public static void main(String[] args) {
        // Creating a specific instance with a name and radius
        Circle circle = new Circle("Circle", 2.0);

        // Printing the identity from the base class
        System.out.println(circle.name);

        // Printing the result of the implemented abstract method
        System.out.println(circle.area());
    }
}
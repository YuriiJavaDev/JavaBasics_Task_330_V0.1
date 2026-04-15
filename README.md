# Graphics Editor: Area Calculation (JavaBasics_Task_330_V0.1)

## 📖 Description
In advanced graphics systems, shapes are treated as abstract entities that share common properties like names but possess unique mathematical behaviors. This project demonstrates how to use an **Abstract Class** to manage shared state (the `name` field) and enforce a specific behavioral contract (the `area()` method). The `Circle` subclass shows the practical application of **Constructor Chaining** to pass data to the parent class and the implementation of geometric formulas using Java's `Math` library.

## 📋 Requirements Compliance
- **Abstract State Management**: Included a `name` field and a corresponding constructor in the `Shape` class.
- **Mathematical Abstraction**: Defined a mandatory `area()` method returning a `double`.
- **Subclass Specialization**: Implemented the `Circle` class with a specific `radius` and area formula.
- **Formula Implementation**: Used $A = pi*r^2$ to calculate the circle's area accurately.

## 🚀 Architectural Stack
- Java 8+ (Abstract Classes, Constructors, Math API)

## 🏗️ Implementation Details
- **Shape**: The abstract base managing the shape's identity and area contract.
- **Circle**: A concrete shape that calculates area based on its radius.
- **GeometryLauncherApp**: The entry point for creating shapes and verifying calculations.

![Area Of Circle](AreaOfCircle.png)

## 📋 Expected result
```text
Circle
12.566370614359172
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_330/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── GeometryLauncherApp.java
    │                 └── graphics/
    │                     ├── shapes/
    │                     │   └── Circle.java
    │                     └── Shape.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.graphics.shapes.Circle;

public class GeometryLauncherApp {

    public static void main(String[] args) {

        Circle circle = new Circle("Circle", 2.0);
        System.out.println(circle.name);
        System.out.println(circle.area());
    }
}
```
```java
package com.yurii.pavlenko.graphics;

public abstract class Shape {
    public String name;

    public Shape(String name) {
        this.name = name;
    }

    public abstract double area();
}
```
```java
package com.yurii.pavlenko.graphics.shapes;

import com.yurii.pavlenko.graphics.Shape;

public class Circle extends Shape {
    private double radius;

    public Circle(String name, double radius) {
        super(name); // Call the parent constructor
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)

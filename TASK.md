### Imagine you're developing a powerful graphics editor that needs to be able to work with a variety of geometric shapes. Each shape has a unique name and, of course, an area, but the method for calculating this area is unique to each shape.

#### - To begin, create an abstract Shape class. Inside it, define a String field named name to store the shape's name and an abstract double area() method that will be responsible for calculating its area.

#### - It's also important to implement a constructor in the Shape class that accepts the shape's name and stores it in the appropriate field.

#### - Now it's time to add one of the most fundamental shapes—the circle. Create a Circle class that your Shape class should inherit from. Add a double radius field to Circle to store the radius and implement a constructor that allows you to set both the circle's name and its radius. Within Circle, you'll also need to implement the area() method so that it returns the area of ​​the circle using the formula π * radius * radius (for π, you can use Math.PI or simply 3.14).

#### - In the program's main method, create an instance of the Circle class, assigning it the name "Circle" and a radius of 2.0. Finally, print the name of the circle and then its area to ensure all calculations are correct.

```java
public class GeometryLauncherApp {
    public static void main(String[] args) {
        // Create a circle named "Circle" with a radius of 2.0
        Circle circle = new Circle("Circle", 2.0);

        // First, print the name of the shape
        System.out.println(circle.name);

        // Then print the area of the circle
        System.out.println(circle.area());
    }
}
```

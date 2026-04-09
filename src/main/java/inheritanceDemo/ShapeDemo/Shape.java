package inheritanceDemo.ShapeDemo;

//8. Write a Java program to create a class called Shape with methods called getPerimeter() 
//and getArea(). Create a subclass called Circle that overrides the getPerimeter() 
//and getArea() methods to calculate the area and perimeter of a circle.

public class Shape {

	private double perimeter;
	private double area;
	
	public double getPerimeter() {
		return perimeter;
	}
	
	public double getArea() {
		return area;
	}
}

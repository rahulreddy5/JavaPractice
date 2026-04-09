package AbstractionDemo;

//2. Write a Java program to create an abstract class Shape with abstract methods calculateArea()
//and calculatePerimeter(). Create subclasses Circle and Triangle that extend the Shape class
//and implement the respective methods to calculate the area and perimeter of each shape.

public abstract class Circle extends Shape {
   private Double radius;

	@Override
	public void calculateArea() {
		System.out.println("area is " + 3.14*radius*radius);
	};
	
	@Override
	public void calculatePerimeter() {
		System.out.println("perimeter is " + 2*3.14*radius);
	};
	
}

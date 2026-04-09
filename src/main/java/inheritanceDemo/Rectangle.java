package inheritanceDemo;

public class Rectangle extends Shape {
	
	double length;
	double width;
	
	@Override
	public void getArea(double length, double width) {
		System.out.println("Area of rectangle: " + length*width);
	}

}

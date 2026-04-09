package inheritanceDemo.ShapeDemo;

public class Circle extends Shape{

	double radius;
	
	@Override
	public double getPerimeter() {
		return 2*3.14*radius;
	}

	@Override
	public double getArea() {
		return 3.14*radius*radius;
	}
}

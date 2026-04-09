package interfaceDemo;

public class Circle implements Shape{

	int radius;
	@Override
	public void getArea() {
		System.out.println("area is: " + 3.14*radius*radius);
	}

}

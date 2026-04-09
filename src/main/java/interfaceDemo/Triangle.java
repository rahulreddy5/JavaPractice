package interfaceDemo;

public class Triangle implements Shape{

	int base;
	int height;
	@Override
	public void getArea() {
		System.out.println("area is: " + base*height/2);
	}

}

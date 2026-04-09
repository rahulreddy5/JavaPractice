package interfaceDemo;

public class Rectangle implements Shape{
// we can declare in this class and use variables
	
	 int length;
	 int width;
	@Override
	public void getArea() {
		System.out.println("area is: " + length*width);
	}

}

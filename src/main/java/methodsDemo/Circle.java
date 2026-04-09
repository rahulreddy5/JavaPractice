package methodsDemo;

public class Circle {
	
private int radius;

public Circle(int radius) {
	this.radius = radius;
}


public int getRadius() {
	return radius;
}

public void setRadius(int radius) {
	this.radius = radius;
}

public void AreaAndCircumference() {
	double area = 3.14*radius*radius;
	double circumference = 2*3.14*radius;
	System.out.println("area is: " + area + " circumference is: " + circumference);
	
}




}

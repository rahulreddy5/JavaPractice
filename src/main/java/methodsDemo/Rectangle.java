package methodsDemo;

public class Rectangle {
   
	int width;
	int height;
	
	public Rectangle(int width, int height){
		this.width = width;
		this.height = height;
		
	}
	
	public void AreaAndPerimeter(){
		int area = width*height;
		int perimeter = 2*(width+height);
		System.out.println("area is "+ area + " perimeter is " + perimeter);
		
	}
	
	
}

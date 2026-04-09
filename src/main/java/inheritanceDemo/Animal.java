package inheritanceDemo;

//1. Write a Java program to create a class called Animal with a method called makeSound(). 
//Create a subclass called Dog that overrides the makeSound() method to bark.

public class Animal {

	public void makeSound() {
		System.out.println("animals make sound");
	}
	
	public void move() {
		System.out.println("animals move!");
	}
}

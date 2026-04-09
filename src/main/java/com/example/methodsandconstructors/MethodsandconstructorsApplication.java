package com.example.methodsandconstructors;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import AbstractionDemo.Lion;
import AbstractionDemo.Tiger;
import inheritanceDemo.Animal;
import inheritanceDemo.Vehicle;
import methodsDemo.Circle;
import methodsDemo.Dog;
import methodsDemo.Person;
import methodsDemo.Rectangle;
import methodsDemo.BankDemo.Account;
import methodsDemo.BankDemo.Bank;
import methodsDemo.BookDemo.Book;
import methodsDemo.BookDemo.ListOfBooks;

@SpringBootApplication
public class MethodsandconstructorsApplication {

	public static void main(String[] args) {
		SpringApplication.run(MethodsandconstructorsApplication.class, args);

		Person p1 = new Person("RK", 30);
		Person p2 = new Person("PK", 40);
		p1.display();
		p2.display();
		
		Dog dog1 = new Dog("tony", "labrador");
		Dog dog2 = new Dog("lucy", "labrador");
		
		dog1.setName("suzy");
		dog2.setBreed("GR");
		
		dog1.display();
		dog2.display();
		
		Rectangle rectangle = new Rectangle(5,5);
		rectangle.AreaAndPerimeter();
		
		Circle circle = new Circle(2);
		circle.AreaAndCircumference();
		
		Book book1 = new Book("AlChemist", "Paulo Coelho", 1);
		Book book2 = new Book("AlChemist 2", "Paulo Coelho 2", 2);
		Book book3 = new Book("AlChemist 3", "Paulo Coelho 3", 3);
		Book book4 = new Book("AlChemist4", "Paulo Coelho", 4);
		
		ListOfBooks books = new ListOfBooks();
		books.addBooks(book1);
		books.addBooks(book2);
		books.addBooks(book4);
		books.removeBooks("AlChemist");
		books.addBooks(book3);
		books.displayBooks();
		
		
		Bank bank = new Bank();
		Account newCustomer = bank.addAccount("Tharun", 12345L, 50000.00);
		System.out.println("Account created successfully for "+ newCustomer.getName());
		System.out.println(bank.getAccount(12345L).getAccountBalance());
		System.out.println(bank.deposit(12345L, 1200000.00));
		System.out.println(bank.withdraw(12345L, 10000.00));	
		
		Animal animal = new Animal();
		animal.makeSound();
		
		Vehicle vehicle = new Vehicle();
		vehicle.drive();
		
		Lion lion = new Lion();
		Tiger tiger = new Tiger();
		lion.sound();
		tiger.sound();
		
		
		Animal animal2 = new Animal();
		Animal dog3 = new Animal();
//		Animal dog4 = new Dog();
		animal2.makeSound();
		animal2.move();
		dog3.makeSound();
		dog3.move();
		
	

	}	

}

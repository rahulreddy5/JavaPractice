
//6. Write a Java program to create a class called "Employee" with a name, job title, and salary attributes,
//and methods to calculate and update salary.


package methodsDemo.EmployeeDemo;

public class Employee {

	private String name;
	private String title;
	private double salary;
	
	public Employee(String name, String title, double salary) {
		this.name = name;
		this.title = title;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public String getTitle() {
		return title;
	}

	public double getSalary() {
		return salary;
	}
	
	public void Display() {
		System.out.println("name:" + name + " title: " + title + " salary: " + salary);
	}
	
}

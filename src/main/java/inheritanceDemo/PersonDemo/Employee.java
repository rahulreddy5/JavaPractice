package inheritanceDemo.PersonDemo;


public class Employee extends Person {

	private int employeeId;
	private String title;
	
	public int getEmployeeId() {
		return employeeId;
	}
	
	@Override
	public String getLastName() {
		return getLastName() + title;
	}
}

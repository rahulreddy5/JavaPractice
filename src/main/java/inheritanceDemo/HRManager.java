package inheritanceDemo;

public class HRManager extends Employee {

	@Override
	public void work() {
		System.out.println("employee must work");
	}
	
	 public void addEmployee() {
		 System.out.println("adding employees");
	 }
}

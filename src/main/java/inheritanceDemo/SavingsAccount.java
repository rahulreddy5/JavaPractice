package inheritanceDemo;

//5. Write a Java program to create a class known as "BankAccount" with methods called
//deposit() and withdraw(). Create a subclass called SavingsAccount that overrides the withdraw() 
//method to prevent withdrawals if the account balance falls below one hundred.

public class SavingsAccount extends BankAccount {

	@Override
	public void withdraw() {
		if(super.accountBalance < 100) {
			 System.out.println("cannot withdraw, balance is below 100!");
		}else {
			System.out.println("withdraw money");
		}
		
	}
}

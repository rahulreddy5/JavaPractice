package AbstractionDemo.BankDemo;

public class SavingsAccount extends BankAccount {

	
	@Override
	public void deposit(int money) {
	System.out.println("balance: " + getAccountBalance() + getMoney());
			}

	@Override
	public void withdraw(int accountBalance) {
	if(getAccountBalance()<100) {
		System.out.println("cannot withdraw");
	}
		
	}

}

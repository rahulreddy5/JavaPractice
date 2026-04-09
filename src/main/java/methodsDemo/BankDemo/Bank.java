package methodsDemo.BankDemo;

import java.util.HashMap;

//7. Write a Java program to create a class called "Bank" with a collection of accounts and methods
//to add and remove accounts, and to deposit and withdraw money.  Also define a class called 
//"Account" to maintain account details of a particular customer.

public class Bank {

	private HashMap<Long, Account> accounts;

	public Bank() {
		accounts = new HashMap<>();
	}

	public Account addAccount(String name, Long accountNumber, Double accountBalance) {
		Account newAccount = new Account();

		newAccount.setName(name);
		newAccount.setAccountNumber(accountNumber);
		newAccount.setAccountBalance(accountBalance);

		accounts.put(accountNumber, newAccount);
		return newAccount;

	}

	public String removeAccount(Long accountNumber) {
		accounts.remove(accountNumber);
		return "Account removed successfully...";
	}

	public Double deposit(Long accountNumber, Double amount) {
		Account result = accounts.get(accountNumber);
		result.setAccountBalance(result.getAccountBalance() + amount);
		accounts.put(accountNumber, result);
		return result.getAccountBalance();
	}

	public Double withdraw(Long accountNumber, Double withdrawAmount) {
		Account results = accounts.get(accountNumber);
		results.setAccountBalance(results.getAccountBalance() - withdrawAmount);
		accounts.put(accountNumber, results);
		return results.getAccountBalance();

	}

	public Account getAccount(Long accountNumber) {
		Account acc = accounts.get(accountNumber);
		return acc;

	}

}
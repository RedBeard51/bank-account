package bank_account;

public class CheckingAccount extends BankAccount {
	private double interestRate;
	
	public void processWithdrawal(double withdrawalAmount) {
		double newBalance = getBalance() - withdrawalAmount;
		if (newBalance <= 0) {
			newBalance -= 30;
			System.out.println("Account overdrawn!\nAccount Balance: " + newBalance);
		}
	}
	public void displayAccount() {
		
	}
	public double getInterestRate() {
		return interestRate;
	}
	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
}

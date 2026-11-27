package bank_account;

public class CheckingAccount extends BankAccount {
	private double interestRate;
	private static final double OVERDRAFT_FEE = 30.0;
	
	public void processWithdrawal(double withdrawalAmount) {
		withdrawal(withdrawalAmount);
		
		if (getBalance() < 0) {
			withdrawal(OVERDRAFT_FEE);
			System.out.println("Account overdrawn! A $30 overdraft fee has been assessed.");
			System.out.printf("Account Balance: %.2f", getBalance());
		}
	}
	public void displayAccount() {
		accountSummary();
		System.out.println("Interest Rate: " + interestRate);
	}
	public double getInterestRate() {
		return interestRate;
	}
	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
}

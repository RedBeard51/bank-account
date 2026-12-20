package bank_account;

public class CheckingAccount extends BankAccount {
	private double interestRate;
	private static final double OVERDRAFT_FEE = 30.0;

	public void processWithdrawal(double withdrawalAmount) {
		withdrawal(withdrawalAmount);

		if (getBalance() < 0) {
			withdrawal(OVERDRAFT_FEE);
			System.out.printf("Account overdrawn! A $%.2f overdraft fee has been assessed.%n", OVERDRAFT_FEE);
			// Improved: overdraft balance now prints with a dollar sign
			System.out.println("Account Balance: " + getFormattedBalance());
		} else {
			// Improved: a successful withdrawal now prints a confirmation message
			System.out.printf("Withdrawal of $%.2f processed.%n", withdrawalAmount);
		}
	}

	public void displayAccount() {
		accountSummary();
		System.out.println("Interest Rate: " + getFormattedRate());
	}

	public double getInterestRate() {
		return interestRate;
	}

	public String getFormattedRate() {
		return String.format("%.2f%%", interestRate * 100);
	}

	public void setInterestRate(double interestRate) {
		if (interestRate < 0) {
			throw new IllegalArgumentException("Interest rate cannot be negative");
		}
		this.interestRate = interestRate;
	}
}

package bank_account;

public class BankAccountTest {

	public static void main(String[] args) {

		System.out.println("1: Withdrawal with a positive balance remaining");
		CheckingAccount account1 = createAccount("Layla", "Bean", 1110, 0.02, 100);
		account1.processWithdrawal(40);
		account1.displayAccount();
		System.out.println();

		System.out.println("2: Withdrawal that overdraws the account");
		CheckingAccount account2 = createAccount("Tommy", "Pickles", 1111, 0.01, 50);
		account2.processWithdrawal(60);
		account2.displayAccount();
		System.out.println();

		System.out.println("3: Invalid negative withdrawal amount");
		CheckingAccount account3 = createAccount("Angelica", "Pickles", 1112, 0.12, 200);
		try {
			account3.processWithdrawal(-50);
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
		account3.displayAccount();
		System.out.println();

		System.out.println("4: Base BankAccount overdraws with no fee");
		BankAccount baseAccount = new BankAccount();
		baseAccount.setFirstName("Phil");
		baseAccount.setLastName("DeVille");
		baseAccount.setAccountID(1113);
		baseAccount.deposit(50);
		baseAccount.withdrawal(60);
		baseAccount.accountSummary();
	}

	private static CheckingAccount createAccount(String firstName, String lastName, int accountID, double interestRate,
			double initialDeposit) {
		CheckingAccount account = new CheckingAccount();
		account.setFirstName(firstName);
		account.setLastName(lastName);
		account.setAccountID(accountID);
		account.setInterestRate(interestRate);
		account.deposit(initialDeposit);
		return account;
	}

}
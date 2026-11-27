package bank_account;

public class BankAccountTest {

	public static void main(String[] args) {
		CheckingAccount chkAcct1 = new CheckingAccount();
		chkAcct1.setFirstName("Layla");
		chkAcct1.setLastName("Bean");
		chkAcct1.setAccountID(1234);
		chkAcct1.deposit(50);
		chkAcct1.processWithdrawal(60);
		chkAcct1.setInterestRate(.015);
		chkAcct1.displayAccount();
		
	}

}

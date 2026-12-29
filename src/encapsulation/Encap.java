package encapsulation;


class BankAccount{
	private double balance;
	public double getbalance(){
		return balance;
	}
	public void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount "+amount+" deposited to your account Successfully");
		} else {
			System.out.println("Invalid amount");
		}
		
	}
	
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Withdrawed successfully");
		} else {
			System.out.println("Insufficent Balance in the account");
		}
	}
}

public class Encap {

	public static void main(String[] args) {
		BankAccount a1=new BankAccount();
		a1.deposit(5000);
		a1.withdraw(2000);
		System.out.println(a1.getbalance());

	}

}

package Test;
abstract class ATM {
	abstract void withdraw();
	abstract void deposite();
}

public class ATMchild extends ATM{
	void withdraw() {
		System.out.println("This is Withdraw");
	}

	void deposite() {
		System.out.println("This is Deposite");
	}

	public static void main(String[] args) {
		ATMchild xy = new ATMchild();
xy.withdraw();
xy.deposite();
	}
}

package Test;
abstract class ATM1 {
	abstract void withdraw();

	abstract void deposite();
}

abstract class ABCD extends ATM1 {

	@Override
	void withdraw() {
		System.out.println("WITHDRAW");
	}

}
public class ATMchild1 extends ABCD {
	@Override
	void deposite() {

		System.out.println("DEPOSITE");
	}

	public static void main(String[] args) {
		ATMchild1 xy = new ATMchild1();
		xy.withdraw();
		xy.deposite();
	}

}

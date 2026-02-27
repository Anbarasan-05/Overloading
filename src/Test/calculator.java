package Test;

public class calculator {
	public calculator() {
		System.out.println("This is Constructor");
	}

	void add()
	{
		System.out.println("Addition: "+(5+3));
	}
	
	void sub()
	{
		System.out.println("Subtraction: "+(5-3));
	}
	void mul()
	{
		System.out.println("Multiplication: "+(5*3));
	}
	void div()
	{
		System.out.println("Division: "+(6/3));
	}
	
	public static void main(String[] args) {
	 System.out.println("Simple calculation");
     calculator abc = new calculator();
     abc.add();
     abc.sub();
     abc.mul();
     abc.div();
	}

}

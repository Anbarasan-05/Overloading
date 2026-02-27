package Test;


	abstract class Abcd
	{
	abstract void m1() ;
	}
public class abstaction extends Abcd 
	{
	void m1()
	{
		System.out.println("method m1");
	}

public static void main(String[] args) 
	{
		abstaction  xy = new abstaction();
		xy.m1();
	}
	}

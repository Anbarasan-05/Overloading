package Test;
//same name of the method with  diff parameter in same class	
public class overloading {
	void m1()
	{
		System.out.println("method m1");
	}
	void m1(int a)
	{
		System.out.println("method " + a);
	}
public static void main(String[] args) {
		overloading  xy = new overloading();
	xy.m1();
	xy.m1(25);
	}
	}



//method overloading

//same name of the method with  diffi in same class		





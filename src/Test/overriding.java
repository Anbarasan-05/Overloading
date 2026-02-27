package Test;
// overriding
//same name of  a method with same parameter in sub class
	class xyz{
	void m1()
	{
		System.out.println("method m1 fsdasdfsdfaro paarent clas");
	}
	}
	public class overriding extends xyz {
		void m1()
		{
			System.out.println("this is overriding");
		}
	public static void main(String[] args) {
		overriding  xy = new overriding();
	xy.m1();
	}
	}

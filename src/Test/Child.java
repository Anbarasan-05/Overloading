package Test;
class GrandFather 
{
	void sugar()
	{
		System.out.println("i am having sugar");
	}
}

class father extends GrandFather{
	void bp()
	{

		System.out.println("I am having BP");
	}
	static void Child() {
		System.out.println("hello");
	}
	
}

public class Child extends father {
 Child() {
		System.out.println("hello");
	}

	
public static void main(String[] args) {
	Child();
	Child  cc = new Child();
	cc.bp();
	cc.sugar();
	
	
}
}



//  OOPS
// inheriance , encpsulation , polymorphism, abstraction
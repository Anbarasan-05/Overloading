package Test;
class Abcs
{
private	int a;
	
public int getA() {
	return a;
}

public void setA(int a) {
	this.a = a;
}

	
}
public class Child2 extends Abcs {
public static void main(String[] args) {
	Child2  xy = new Child2();
    xy.setA(22);
    System.out.println(xy.getA());
}
}




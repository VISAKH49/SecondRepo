package inheritance;

public class Child1 extends HierParent {
	public void display1()
	{
		System.out.println("Child1");
		
	}
	public static void main(String[]args)
	{
		Child1 sc = new Child1();
		sc.display1();
		sc.muldisplay();
		
	}

}

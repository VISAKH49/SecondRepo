package inheritance;

public class MulChild extends MultiIntermediate  {
	public void display()
	{
		System.out.println("MULCHILD");
	}

	public static void main(String[] args) {
		MulChild obj = new MulChild();
		obj.display();
		obj.display1();
		obj.muldisplay();
		

	}

}

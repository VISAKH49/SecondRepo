package overriding;

public class ChildMethodOverriding extends ParentMethodOverriding
{
	public void display()
	{
		super.display();
		System.out.println("this is child");
	}
	public void secondDisplay(int b)
	{
		super.secondDisplay(44);
		System.out.println(b);
	}
	public void thirdDisplay(String c)
	{
		
	    super.thirdDisplay("hii");
		System.out.println(c);
	}

	public static void main(String[] args) 
	{
		
		ChildMethodOverriding sc =  new ChildMethodOverriding();
		sc.display();
		sc.secondDisplay(22);
		sc.thirdDisplay("visakkh");
	}

}

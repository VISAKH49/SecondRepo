package superkkeyword;

public class SuperChild extends SuperParent {
	String color = "black";
	public void display()
	{
		
		System.out.println(super.color);
	}

	public static void main(String[] args) {
		SuperChild sc = new SuperChild();
		
		System.out.println(sc.color);
		// TODO Auto-generated method stub
sc.display();
	}

}

package inheritance;

public class SingleChild extends SingleParent{
	public void childdisplay()
	{
		System.out.println("child class");
	}

	public static void main(String[] args) {
		SingleChild obj= new SingleChild();
		obj.childdisplay();
		obj.display();
		SingleParent object = new SingleParent();
		object.display();
		// TODO Auto-generated method stub

	}

}

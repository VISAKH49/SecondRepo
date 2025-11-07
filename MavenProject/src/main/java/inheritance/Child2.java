package inheritance;

public class Child2 extends HierParent {
	
		public void display()
		{
			System.out.println("Child2");
		}

		public static void main(String[] args) {
			Child1 obj = new Child1();
	
			obj.display1();
			obj.muldisplay();
			

		}

}

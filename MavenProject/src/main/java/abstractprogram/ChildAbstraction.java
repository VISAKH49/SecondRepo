package abstractprogram;

public class ChildAbstraction extends ParentAbstraction {

	public static void main(String[] args) {
		ParentAbstraction pa = new ChildAbstraction();
		pa.display();
		ChildAbstraction ch = new ChildAbstraction();
		ch.displaySecond();
	}

	@Override
	public void display() {
		System.out.println("parent abstraction");
	}
	public void displaySecond()
	{
		System.out.println("child");
	}

}

package interfacepackage;

public interface ParentInterface {
	public static final int a=4;
	int b=7;
	
	public abstract void display();
	public static void displayOne()
	{
		System.out.println("static");
	}
	default void displayTwo() {
		
		System.out.println("default");
	}

}

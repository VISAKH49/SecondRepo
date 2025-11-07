package interfacepackage;

public class ChildInterface implements Interface1, Interface2, Interface3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildInterface ch = new ChildInterface();
		ch.interfaceOneDisplay();
		ch.interfaceTwoDisplay();
		ch.interfaceThreeDisplay();

	}
	public void interfaceThreeDisplay() {
		System.out.println("third interface");
	}
	public void interfaceTwoDisplay() {
		System.out.println("second interface");
	}
	public void interfaceOneDisplay() {
		System.out.println("first interface");
	}

}

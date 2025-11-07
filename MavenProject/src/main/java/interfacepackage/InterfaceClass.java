package interfacepackage;

public class InterfaceClass  implements ParentInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InterfaceClass obj = new InterfaceClass();
		obj.display();
		obj.displayTwo();
		ParentInterface.displayOne();
		System.out.println(obj.a);
		ParentInterface obj1 = new InterfaceClass();
		obj1.display();
		obj1.displayTwo();
		obj.displayThree();
		//obj1.displayThree();error cannot called
		
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("interface");
		
	}
	public void displayThree() {
		System.out.println("method from child");
	}

}

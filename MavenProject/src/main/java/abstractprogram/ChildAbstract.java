package abstractprogram;

public class ChildAbstract extends ParentAbstract{

	public static void main(String[] args) {
		ChildAbstract ca = new ChildAbstract();
		ca.display();
        
        System.out.println(ca.paraDisplay(8));
	}

	@Override
	public void display() {
		System.out.println("abstract method");
	
		
	}

	@Override
	public int paraDisplay(int a) {
		// TODO Auto-generated method stub
		return a;
	}

}

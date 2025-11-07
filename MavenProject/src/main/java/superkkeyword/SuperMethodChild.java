package superkkeyword;

public class SuperMethodChild extends SuperMethodParent {

	public void childDisplay()
	{
		super.parentDisplay();
		super.parentDis("visakh");
		System.out.println("child method");
	}
	public void childDis()
{ 
		
		System.out.println("second method");
}
	public static void main(String[] args) {
		SuperMethodChild sm = new SuperMethodChild();
		sm.childDisplay();
		// TODO Auto-generated method stub

	}

}

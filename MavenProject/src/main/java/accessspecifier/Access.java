package accessspecifier;

public class Access {
	public void pubDisplay()
	{
		System.out.println("public method");
	}
	private void privDisplay()
	{
		System.out.println("private method");
	}
	protected void protDisplay()
	{
		System.out.println("protected method");
	}
	void defaDisplay()
	{
		System.out.println("default method");
	}
	public static void main(String[] args) {
		Access obj = new Access();
		obj.pubDisplay();
		obj.privDisplay();
		obj.protDisplay();
		obj.defaDisplay();
		
		// TODO Auto-generated method stub

	}

}

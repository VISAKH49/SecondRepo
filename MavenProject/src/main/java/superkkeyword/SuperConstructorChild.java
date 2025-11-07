package superkkeyword;

public class SuperConstructorChild extends SuperConstructorParent {
	public SuperConstructorChild()
	{
		super("VISAKH");
		System.out.println("child cons");
	}
	public SuperConstructorChild(int a)
	{
		super();
		System.out.println(a);
	}
	public SuperConstructorChild(String n)
	{
		this(81);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SuperConstructorChild sc = new SuperConstructorChild();
		SuperConstructorChild scc = new SuperConstructorChild(74);
	}

}

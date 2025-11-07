package encapsulation;

public class EncapChild {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EncapParent en = new EncapParent();
		en.setAge(25);
		System.out.println(en.getAge());
		en.setWord("hii");
	    System.out.println(en.getWord());
	}

}

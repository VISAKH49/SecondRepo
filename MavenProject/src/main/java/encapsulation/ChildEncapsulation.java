package encapsulation;

public class ChildEncapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ParentEncapsulation ep= new ParentEncapsulation();
		ep.setAge(45);
		System.out.println(ep.getAge());
		ep.setName("VISAKH");
		System.out.println(ep.getName());
	}

}


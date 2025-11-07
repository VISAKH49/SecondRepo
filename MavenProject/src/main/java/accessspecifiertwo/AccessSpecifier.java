package accessspecifiertwo;

import accessspecifier.Access;// import from another package

public class AccessSpecifier extends Access {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccessSpecifier obj = new AccessSpecifier();
		obj.protDisplay();
		//obj.defaultmethod(): the method defaultMethod() FROM the type modifier is not visible
		//obj.privatemethod(): the method privateMethod() FROM the type modifier is not visible
		obj.pubDisplay();
		Access obj1 = new Access();
		obj1.pubDisplay();

	}

}

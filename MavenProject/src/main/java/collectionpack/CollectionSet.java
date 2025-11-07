package collectionpack;

import java.util.HashSet;
import java.util.Set;

public class CollectionSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set <String> S = new HashSet<String>();
		S.add("one");
		S.add("two");
		S.add("three");
		S.add("FOUR");
		System.out.println(S);
		//addAll(),containsAll(),remove(),size(),clear()
		Set<String> A = new HashSet<String>();
		A.add("six");
		A.add("seven");
		A.add("eight");
		A.add("nine");
		System.out.println(A);
		System.out.println(S.addAll(A));
		System.out.println(S);
		A.clear();
		System.out.println(A);
		System.out.println(A.isEmpty());
        S.add("one");
        System.out.println(S);
	}

}

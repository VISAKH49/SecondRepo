package collectionpack;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <String> li = new ArrayList<String>();
		li.add("red");
		li.add("yellow");
		li.add("blue");
		li.add("green");
		System.out.println(li);
		
		ArrayList <String> fi = new ArrayList<String>();
		fi.add("apple");
		fi.add("orange");
		fi.add("graps");
		fi.add("banana");
		
        System.out.println(fi);
        //addAll: add2 list or combine 2 list
        System.out.println(li.addAll(fi));
        System.out.println(li);
        
        //containAll:to check a list present in another list
        System.out.println(li.containsAll(fi));
        System.out.println(fi.addAll(li));
        System.out.println(fi.containsAll(li));
        Iterator <String> it = fi.iterator();
        while(it.hasNext())
        {
        	System.out.println(it.next());
        }
        it.remove();
        System.out.println(fi);
	}

}

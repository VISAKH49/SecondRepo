package collectionpack;

import java.util.ArrayList;
import java.util.List;

public class CollectionList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> li=new ArrayList<String>();
		//Add method : to add an element/object into the collection
		li.add("red");
		li.add("blue");
		li.add("white");
		li.add("black");
		System.out.println(li);
		//set method : used to set new el
		System.out.println(li.set(3, "orange"));
		//index(): to return index of the element	
		System.out.println(li.indexOf("blue"));
		li.add("red");
		System.out.println(li);
		System.out.println(li.indexOf("red"));//it will only give the first occurenec
		System.out.println(li.lastIndexOf("red"));//last occurence of element
		//remove: used to remove the particular index of element
		li.remove(4);
		System.out.println(li);
		//get: to get a particular element in given index
		System.out.println(li.get(0));
		//contains: to check particular element present in the list/collection
		System.out.println(li.contains("blue"));
		System.out.println(li.contains("pink"));
		//isEmpty: to check whether the collection is empty or not, if empty return is true 
		System.out.println(li.isEmpty());
		//size(): to find the length
		System.out.println(li.size());
		for(int i=0;i<=3;i++)
		{
			System.out.println(li.get(i));
		}
		for(String cl:li)
		{
			System.out.println(cl);
		}
	}

}

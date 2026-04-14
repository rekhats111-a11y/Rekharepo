package collection;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
	
		ArrayList<String> li = new ArrayList<>();
//add
		li.add("apple");
		li.add("bnana");
		li.add("apple");
		li.add("mango");
		System.out.println(li);
		
		//add(index)
		li.add(1,"orange");
		System.out.println(li);
 //get
		System.out.println(li.get(1));

}
}

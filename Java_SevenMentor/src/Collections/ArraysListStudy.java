package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ArraysListStudy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		In object every type of data types we can add
		ArrayList<Object> al=new ArrayList<Object>();
		
//		In string object,only string data types we can add
//		ArrayList<String> st=new ArrayList<String>(); //For strings
		
//		In integer object,only integer data types we can add
//		ArrayList<Integer> in=new ArrayList<Integer>();//for integers
		
		al.add("pune");
		al.add("satara");
		al.add("Jalgaon");
		al.add(1);
		al.add(43);
		al.add("pink");
		al.add("red");
		System.out.println(al);
		al.addFirst("purple");
		al.add("Purple");
		al.add("black");
		al.addLast(100);
		System.out.println(al);
		System.out.println(al.contains("black"));
		Object al2 = al.clone();
		System.out.println(al2);
		al.add(al2);
		System.out.println(al);
		System.out.println(al.get(3));
		System.out.println(al.equals(al2));
		System.out.println(al.getFirst());
		System.out.println(al.getLast());
		System.out.println(al.hashCode());
		System.out.println(al.indexOf("pink"));
		System.out.println(al.lastIndexOf("black"));
		System.out.println(al.reversed());
		
		System.out.println("---------------Using for loop-----------------");
		for(int i=0;i<al.size();i++) {
			System.out.println(al.get(i));
		}
		
		System.out.println("---------------Using for each loop-----------------");
		for(Object obj:al) {
			System.out.println(obj);
		}
		
		System.out.println("---------------Using Iterator-----------------");
		Iterator<Object> al1 = al.iterator();
		while(al1.hasNext()) {
			System.out.println(al1.next());
		}
		
		System.out.println("---------------Using List Iterator-----------------");
		ListIterator<Object> li = al.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());
		}

    }
	

}

	

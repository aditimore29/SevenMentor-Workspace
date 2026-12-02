package Collections;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class Vector_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Vector<Object> vec=new Vector<Object>();
		 vec.add("maharashtra");
		 vec.add("pune");
		 vec.add(20);
		 vec.add("red");
		 vec.add(100);
		 vec.add(20.2);
		 vec.add("pink");
		 System.out.println(vec);
		 System.out.println(vec.contains("red"));
		 System.out.println(vec.clone());
		 System.out.println(vec.firstElement());
		 System.out.println(vec.lastElement());
		 System.out.println(vec.get(3));
		 System.out.println(vec.getFirst());
		 System.out.println(vec.getLast());
		 Object vec2 = vec.clone();
		 System.out.println(vec.equals(vec2));
		 System.out.println(vec.reversed());
		 System.out.println(vec.hashCode());
		 vec.addFirst("first element");
		 vec.addLast("last");
		 System.out.println(vec);
		 vec.removeFirst();
		 vec.removeLast();
		 System.out.println(vec);
		 System.out.println(vec.lastIndexOf("red"));
		 System.out.println(vec.indexOf(2));
		 System.out.println(vec.removeFirst());
		System.out.println(vec.elementAt(3)); 
		
		
			System.out.println("---------------Using for loop-----------------");
			for(int i=0;i<vec.size();i++) {
				System.out.println(vec.get(i));
			}
			
			System.out.println("---------------Using for each loop-----------------");
			for(Object obj: vec) {
				System.out.println(obj);
			}
			
			System.out.println("---------------Using Iterator-----------------");
			Iterator<Object> it = vec.iterator();
			while(it.hasNext()) {
				System.out.println(it.next());
			}
			
			System.out.println("---------------Using List Iterator-----------------");
			ListIterator<Object> li = vec.listIterator();
			while(li.hasNext()) {
				System.out.println(li.next());
			}
			
			System.out.println("---------------Using Enumrator-----------------");
			Enumeration<Object> enu = vec.elements();
			while(enu.hasMoreElements()) {
				System.out.println(enu.nextElement());
			}
				
			

	}

}

package Collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class Linked_Hashset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashSet<Object> lhs=new LinkedHashSet<Object>();
		lhs.add(32);
		lhs.add(32);
		lhs.add(54);
		lhs.add(04);
		lhs.add(null);
		lhs.add(null);
		lhs.add(73);
		lhs.add(72);
		lhs.add(82);
		lhs.add(92);
		lhs.add(83);
		lhs.add(52);
		
		System.out.println(lhs); ////prints only 1 null because it accepts 1 null value
		System.out.println(lhs.size());
		System.out.println(lhs.clone());
		Object ss = lhs.clone();
		System.out.println(lhs.equals(ss));
		System.out.println(lhs.containsAll((Collection<?>) ss));
		System.out.println(lhs.getFirst());
		System.out.println(lhs.getLast());
		System.out.println(lhs.isEmpty());
		System.out.println(lhs.remove(43));
		System.out.println(lhs.removeFirst());
		System.out.println(lhs.reversed());
		System.out.println(lhs.removeLast());
		
		System.out.println("---------------Using Iterator-----------------");

		Iterator<Object> it = lhs.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		System.out.println("---------------Using for each-----------------");
		for(Object fe:lhs) {
			System.out.println(fe);
		}
		
	}

}

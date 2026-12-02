package Collections;

import java.util.HashSet;
import java.util.Iterator;

public class Hash_Set {
	public static void main(String[] args) {
		HashSet<Object> hs=new HashSet<Object>();
		hs.add(32);
		hs.add(54);
		hs.add(04);
		hs.add(null);
		hs.add(null);
		hs.add(73);
		hs.add(72);
		hs.add(82);
		hs.add(92);
		hs.add(83);
		hs.add(52);
		System.out.println(hs);//prints only 1 null because it accepts 1 null value
		System.out.println(hs.size());
		Object vs = hs.clone();
		System.out.println(hs.clone());
		System.out.println(hs.equals(vs));
		System.out.println(hs.contains(43));
		System.out.println(hs.isEmpty());
		System.out.println(hs.remove(null));
		System.out.println(hs);
		
		System.out.println("---------------Using Iterator-----------------");

		Iterator<Object> it = hs.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
			
			System.out.println("---------------Using for each-----------------");
			for(Object fe:hs) {
				System.out.println(fe);
			}
			
			
		}
	}
	
}

package Collections;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class linkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Object> ll=new LinkedList<Object>();
		ll.add("neha");
		ll.add("pooja");
		ll.add(20);
		ll.add(57);
		ll.add(30);
		ll.add("pooja");
		ll.add(22);
		System.out.println(ll);
		ll.add(2, "krishna");
		System.out.println(ll);
		ll.addFirst(1);
		ll.addLast(30);
		System.out.println(ll);
		Object l2 = ll.clone();
		System.out.println(l2);
		System.out.println(ll.reversed());
		System.out.println(ll.contains("neha"));
		System.out.println(ll.equals(l2));
		System.out.println(ll.get(5));
		System.out.println(ll.getFirst());
		System.out.println(ll.getLast());
		System.out.println(ll.hashCode());
		System.out.println(ll.lastIndexOf("pooja"));
		System.out.println(ll.indexOf(30));
		System.out.println(ll.offer("pink"));
		System.out.println(ll.offerFirst("first"));
		System.out.println(ll.offerLast("last"));
		System.out.println(ll);
		System.out.println(ll.peek());
		System.out.println(ll.peekFirst());
		System.out.println(ll.peekLast());
		System.out.println(ll);
		System.out.println(ll.poll());
		System.out.println(ll.pollFirst());
		System.out.println(ll.pollLast());
		System.out.println(ll.pop());
		System.out.println(ll.pollLast());
		System.out.println(ll.remove());
		
		ll.push("first push");
		System.out.println(ll);
		
		System.out.println("---------------Using for loop-----------------");
		for(int i=0;i<ll.size();i++) {
			System.out.println(ll.get(i));
		}
		
		
		System.out.println("---------------Using for each loop-----------------");
		
		for(Object obj:ll) {
			System.out.println(obj);
		}
		
		System.out.println("---------------Using Iterator-----------------");
		Iterator<Object> l4 = ll.iterator();
		while(l4.hasNext()) {
			System.out.println(l4.next());
		}
		
		System.out.println("---------------Using List Iterator-----------------");
		ListIterator<Object> li = ll.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());
		}

				
		
	}
	

}

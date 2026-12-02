package Collections;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class Priority_Queue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<Object> pq=new PriorityQueue<Object>();
		pq.add(29);
		pq.add(32);
		pq.add(433);
		pq.add(43);
		pq.add(65);
		pq.add(32);
		pq.add(43);
		pq.add(98);
		pq.add(65);
		pq.add(90);
		
	
		System.out.println(pq.isEmpty());
		System.out.println(pq.contains(90));
		System.out.println(pq.offer(95));
		System.out.println(pq);
		System.out.println(pq.peek());
		System.out.println(pq);
		System.out.println(pq.poll());
		System.out.println(pq);
		
		System.out.println(pq.remove());
		
		System.out.println("---------------Using Iterator-----------------");
		Iterator<Object> it = pq.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
			
		System.out.println("---------------Using for each-----------------");
		for(Object fe:pq) {
			System.out.println(fe);
		}
	}

}

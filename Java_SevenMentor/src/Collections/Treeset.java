package Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class Treeset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 TreeSet<Object > ts = new TreeSet<>();
	        
	        ts.add(123);
	        ts.add(78);
	        ts.add(90);
	        ts.add(54);
	        ts.add(32);
	        ts.add(11);
	        ts.add(8);
	        ts.add(98);
	        ts.add(98);			//Removes duplicates while printing because set doesn't allow duplicates.
//	        ts.add(null);	//null values not allowed. Error- java.lang.NullPointerException
	        ts.add(34);
	        ts.add(65);
	        ts.add(53);
	        ts.add(95);
	        ts.add(93);
	        System.out.println(ts);
	        System.out.println("GetFirts "+ts.getFirst());
	        System.out.println("GetLast "+ ts.getLast());
	        System.out.println("Cloned" + ts.clone());
	        System.out.println("Ceiling " +ts.ceiling(78));
	        NavigableSet<Object> ds = ts.descendingSet();
	        System.out.println("Descending " +ds);
	        System.out.println("Floor "+ts.floor(32));
	        System.out.println("Contains "+ts.contains(4));
	        System.out.println(" size "+ts.size());
	        System.out.println("To string "+ts.toString());
	        System.out.println(" Equals "+ts.equals(ds));
	        System.out.println("Higher "+ts.higher(90));
	        System.out.println("Lower "+ts.lower(78));
	        System.out.println(" isEmpty "+ts.isEmpty());
	        System.out.println("Last "+ts.last());
	        System.out.println("poll First "+ ts.pollFirst());
	        System.out.println("poll Last "+ts.pollLast());
	        System.out.println(ts);
	        System.out.println("Remove " +ts.remove(8));
	        System.out.println("RemoveFirst "+ ts.removeFirst());
	        System.out.println("RemoveLastt "+ ts.removeLast());
	        System.out.println("Reversed "+ ts.reversed());
	        System.out.println(ts);
	        System.out.println("Subset " +ts.subSet(32, 65));
	        System.out.println("tailset "+ ts.tailSet(65));
	        
			System.out.println("---------------Using for each loop-----------------");
			for(Object obj :ts) {
				System.out.println(obj);
			}
	        
			System.out.println("---------------Using for Iterator-----------------");

	       Iterator<Object> it = ts.iterator();
	        
	       while(it.hasNext()) {
	    	   System.out.println(it.next());
	       }

	}

}

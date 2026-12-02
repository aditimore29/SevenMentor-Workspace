package Collections;

import java.util.ArrayList;

public class IntegerObj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> in=new ArrayList<Integer>();
		in.add(12);
		in.add(43);
		in.add(98);
		in.add(34);
		in.add(12);
		System.out.println(in);
		
		System.out.println(in.size());
		in.addFirst(1);
		in.addLast(32);
		System.out.println(in);
		System.out.println(in.clone());
		System.out.println(in.contains(12));
		System.out.println(in.get(3));
		System.out.println(in.reversed());
		System.out.println(in.lastIndexOf(12));
	}

}

package Collections;

import java.util.ArrayList;

public class StringColloections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> str = new ArrayList<String>();
		str.add("aditi");
		str.add("rajendra");
		str.add("sangita");
		str.add("more");
		str.add("aditi");
		System.out.println(str.size());
		System.out.println(str.get(3));
		System.out.println(str.remove(2));
		System.out.println(str.lastIndexOf("aditi"));
		System.out.println(str.reversed());
	}

}

package Tasks_Set;

import java.util.Scanner;

public class Q35I_DistanceOf_X1Y1_X2Y2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter valuess of x1,y1,x2,y2 and radius");
		Scanner sc=new Scanner(System.in);
		int x1=sc.nextInt(),y1=sc.nextInt(),x2=sc.nextInt(),y2=sc.nextInt();
		float r=sc.nextFloat();
		float distance = (float) (r*Math.acos(Math.sin(x1)* Math.sin(x2)+Math.cos(x2)*Math.cos(x2)+Math.cos(y1-y2)));
//				d = radius * arccos(sin(x1) * sin(x2) + cos(x1) * cos(x2) * cos(y1 - y2))
		System.out.println(distance);

	}

}

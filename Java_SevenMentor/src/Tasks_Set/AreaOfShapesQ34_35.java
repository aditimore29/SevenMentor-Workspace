package Tasks_Set;

import java.util.Scanner;

public class AreaOfShapesQ34_35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter side");
		Scanner sc=new Scanner(System.in);

		int side=sc.nextInt();

		double area=(6*Math.pow(side, 2)/(4*Math.tan(Math.PI/6)));
		System.out.println("Area ="+area);
		
		
		System.out.println("Enter side ");
		int n=sc.nextInt();
		System.out.println("Enter length");
		int s=sc.nextInt();
		
		double areaPolygaon=(n*Math.pow(s, 2)/(4*Math.tan(Math.PI/n)));
		System.out.println("araa of polygaon is" +areaPolygaon);
		
	}

	}

package Accenture_Prac;

import java.util.Arrays;

public class Second_Large {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {43,24,53,2,742,43,742,86},max=0,tmp=0;
		
		Arrays.sort(arr);
//		System.out.println(Arrays.toString(arr));
//		if(arr[arr.length-1]==arr[arr.length-2])
//			System.out.println(arr[arr.length-3]);
//		else
//			System.out.println(arr[arr.length-2]);
		
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]);
			
		}
		
}
}
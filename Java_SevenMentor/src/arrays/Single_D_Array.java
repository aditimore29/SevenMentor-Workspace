package arrays;

import java.util.Arrays;

public class Single_D_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {1,53,64,6,4};
		for(int i=0;i<=arr.length-1;i++) {
			System.out.println(arr[i]);
		}
		
		
		System.out.println("Sorted Array in Ascending Order");
		Arrays.sort(arr);
		for(int i=0;i<=arr.length-1;i++) {
			System.out.println(arr[i]);
		}
		
		System.out.println("Sorted Array in Desending Order");
		Arrays.sort(arr);
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]);
		}
		
		String str[]= new String[3];
		str[0]="grapes";
		str[1]="banana";
		str[2]="licchi";
		
		System.out.println("Sorted Array in Ascending Order");
		Arrays.sort(str);
		for(int i=0;i<=str.length-1;i++) {
			System.out.println(str[i]);
		}
		
		char ch[]= {'a','i','t','s'};
		Arrays.sort(ch);
		System.out.println("Sorted Array in Ascending Order");
		for(int i=0;i<=ch.length-1;i++) {
			System.out.println(ch[i]);
		}

	}

}

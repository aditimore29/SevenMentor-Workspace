package arrays;

import java.util.Arrays;

public class Multi_D_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num[][]= {{1,4,6},{6,9,9},{0,2,8}};
		for(int row=0;row<=2;row++) {
			for(int col=0;col<=2;col++) {
				System.out.print(num[row][col]+" ");
			}
			System.out.println();
		}
		char ch[][]= {{'a','y','w'},{'u','t','w'},{'s','b','w'}};
		for(int i=0;i<=2;i++) {
			for(int j=0;j<=2;j++) {
//				System.out.print(ch[i][j]+" ");
				System.out.print(Character.toUpperCase(ch[i][j])+ " ");
			}
			System.out.println();
		}
		
		String colors[][]= {{"red","pink"},{"blue","green"},{"purple","black"},{"choclate","voilet"}};
		for(int i=0;i<colors.length;i++) {
			for(int j=0;j<colors[i].length;j++) {
//                System.out.print(toCamelCase(colors[i][j]) + " ");
                System.out.print(colors[i][j].toUpperCase()+" ");

			}
			System.out.println();
		}
	}

}

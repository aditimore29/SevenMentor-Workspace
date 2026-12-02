package Pattern_Programs;

public class Start_Patterns {

	public static void main(String[] args) {
//      *
//      **
//      ***
//      ****
//      *****
		
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		
//      	*
//         **
//        ***
//       ****
//      *****
		int space=4;
		int star=1;
		for(int row=0;row<5;row++) {
			for(int k=0;k<=space;k++) {
				System.out.print(" ");
			}
			
			for(int j=0;j<=row;j++) {
				System.out.print("*");
			}
			
			System.out.println();
			space--;
			star++;
		}
		
//      *****
//      ****
//      ***
//      **
//      *
		
		for(int i=5;i>=1;i--) {
			for(int j=5;j<=i;j--)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}

}

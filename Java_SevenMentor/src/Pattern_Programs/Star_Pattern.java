package Pattern_Programs;

public class Star_Pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for(int i=1;i<=5;i++) {
			for(int j=5;j>=i;j--) {
				System.out.print("*");
			}
			System.out.println("");
		}
		
		 int star1 = 5;

		    for (int k = 1; k <= 5; k++) {

		        for (int m = 1; m <= star1; m++) {
		            System.out.print("*");
		        }

		        System.out.println();
		        star1--;
		    
		    }
		    
		    int star = 1;
	        //row--5   clm---5
	        for(int i = 1;i<=5;i++) 
	        {
	            for(int j = 1 ; j<=star;j++) 
	            {
	                System.out.print("*");
	            }
	            System.out.println();
	            star++;
	        }
	        
//	        
//          *
//         **
//        ***
//       ****
//      *****
      
      int space = 4 ;
      int star2 = 1 ;
      
      for(int i = 1 ; i<=5 ;i++) 
      {
          for(int j = 1 ; j<=space;j++) 
          {
              System.out.print(" ");
          }
          for(int k = 1 ;k<=star2;k++) {
              System.out.print("*");
          }
          
          System.out.println();
          space--;
          star2++;
      }
	

//  *****
//   ****
//    ***
//     **
//      *


      
      
//    *********
//    *******
//     *****
//      ***
//       *
	
    int space5 = 0;
    int star5 = 9;
    
    for(int i = 1 ; i<=5;i++) 
    {
        for(int j=1;j<=space5;j++) 
        {
            System.out.print(" ");
        }
        for(int k = 1 ;k<=star5;k++)
        {
            System.out.print("*");
        }
        
        System.out.println();
        space5++;
        star5=star5-2;
    }
    
    System.out.println();
//   	*
//     ***
//    *****
//   *******
//  *********
//  
//  *
// * *
//* * *
//* * * *
//* * * * *


int space3 = 4 ; int star3 = 1 ;

for(int i = 1;i<=5;i++) {
   for(int j = 1 ; j<=space3;j++) 
   {
       System.out.print(" ");
   }
   for(int k = 1 ; k<=star3;k++)
   {
       System.out.print("* ");
   }
   System.out.println();
   space3--;
   star3++;
}


    
}
}

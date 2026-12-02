package Pattern_Programs;

public class Star_Pattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//      ******
//      *****
//      ****
//      ***
//      **
//      *
//      **
//      ***
//      ****
//      *****
//      ******
      
      int star = 6;
      
      for(int i = 1 ;i<=11;i++) 
      {
          
          for(int j = 1 ;j<=star;j++) 
          {
              System.out.print("*");
          }
          System.out.println();
          
          if(i<6) 
          {
              star--;
          }
          else 
          {
              star++;
          }
      }
      
      System.out.println();
      
//      ******
//       *****
//        ****
//         ***
//          **
//           *
//          **
//         ***
//        ****
//       *****
//      ******
      
      int star1 = 6;
      int space1=0;	
      
      for(int i = 1 ;i<=11;i++) 
      {
          
          for(int j = 1 ;j<=star;j++) 
          {
              System.out.print("*");
          }
          System.out.println();
          
          
          if(i>6) 
          {
              star1++;
          		space1--;
          }
          else 
          {
              star1--;
          		space1++;
          }
      }
	}
 
	
}

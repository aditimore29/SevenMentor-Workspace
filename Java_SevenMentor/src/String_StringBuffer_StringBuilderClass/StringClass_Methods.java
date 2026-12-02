package String_StringBuffer_StringBuilderClass;

public class StringClass_Methods {
	 public static void main(String[] args) {
	        //1. length()
	        
	        String a1 ="BhudhBhushan";
	        
	        System.out.println(a1.length());
	        
	        int L = a1.length();
	        System.out.println(L);
	        
	    //    2. touppercase()
	        
	        String a2="vishakhapattanam";
	        System.out.println(a2.toUpperCase());
	        String A2 = a2.toUpperCase();
	        System.out.println(A2);
	        System.out.println(A2.length());
	        
	        //toLowerCase
	        
	        String a3 = "PUNE";
	        System.out.println(a3.toLowerCase());

	        //4. equals() 
	        
	        String f1 = "Sinhgad";
	        String f2 = "Sinhgad";
	        String ff = "Rajgad";
	        String f7 = new String("Sinhgad");
	        String f3 = new String("Purandar");
	        String f4 = new String("Purandar");
	        String f5 = new String("PURANDAR");
	        
	        System.out.println(f3==f5);
	        System.out.println(f4.equals(f5));
	        System.out.println(f4.equalsIgnoreCase(f5));
	        
	        //6. contains() 
	        String a6 = "Indian";
	        System.out.println(a6.contains("dian"));
	        
	        //7. isEmpty()
	        
	        String b1 ="";
	        System.out.println(b1.length());
	        System.out.println(b1.isEmpty());
	        
	        // isblank
	        String b2 ="             ";
	        System.out.println(b2.isBlank());
	        
	        
	        //8. charAt
	        
	        String b3 ="Mumbai";
	        System.out.println(b3.charAt(5));
	        
	        
	        //9. endsWith
	        String b4 ="Ramayan";
	        System.out.println(b4.endsWith("yan"));
	        
	        //10. startsWith
	        
	        String b5 ="SevenMentor";
	        System.out.println(b5.startsWith("Sev"));
	        
	        
	        //11. substring
	        
	        String b6 = "Memorable";
	        
	        System.out.println(b6.substring(4));
	        System.out.println(b6.substring(2, 6));
	        String sbs = b6.substring(2, 6);
	        System.out.println(sbs.toUpperCase());
	        
	        
	        //12. concat
	        String n1 ="Software";
	        String n2 ="Testing";
	        
	        System.out.println(n1.concat(n2));
	        System.out.println(n1.concat(n2).concat(" With ").concat(" Automation"));
	    
	    String h1 ="Bhumi";
	    System.out.println(h1.indexOf('z'));
	    
	    String h2="Mahabharat";
	    System.out.println(h2.indexOf('a'));
	    System.out.println(h2.lastIndexOf('a'));
	    System.out.println(h2.indexOf('a', 4));
	    
	    String j1 ="Occupressure";
	    
	    System.out.println(j1.replace('e', 'a'));
	    System.out.println(h2.replace("ha", "mn"));
	    
	    
	    }

}

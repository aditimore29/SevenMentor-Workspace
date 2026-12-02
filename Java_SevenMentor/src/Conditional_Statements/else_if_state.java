package Conditional_Statements;

public class else_if_state {
	public static void main(String[] args) {
		String signal ="Green";
		if(signal=="Red") {
			System.out.println("You should stop");
		} else if(signal=="Yellow") {
			System.out.println("You should ready to drive");
		} else if(signal=="Green") {
			System.out.println("You can go");
		}
		
		int i=6;
		if(i==1) {
			System.out.println("Jan");
		} else if(i==2) {
			System.out.println("Feb");
		} else if(i==3) {
			System.out.println("Mar");
		} else if(i==4) {
			System.out.println("Apr");
		} else if(i==5) {
			System.out.println("May");
		} else if(i==6) {
			System.out.println("June");
		}
		
		String season="Summar";
		if(season=="Winter") {
			System.out.println("Its' very cold");
		}
		else if(season=="Rainny") {
			System.err.println("It's heavy rainy outside");
		} else if(season=="Summar") {
			System.out.println("It's sooo hot!!!!!");
		}
	}
}

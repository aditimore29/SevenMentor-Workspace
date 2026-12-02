package Conditional_Statements;

public class nested_if {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int amount,pin;
		char receipt;
		pin=123;
		amount=50000;
		receipt='y';
		if(pin==123) {
			System.out.println("Pin is correct");
			if(amount==50000) {
				System.out.println("your amount is " +amount);
				if(receipt=='y') {
					System.out.println("Please collect your receipt. Thank you !!!");
				} else {
					System.out.println("You have selected no for receipt.. Thanks !!!");
				}
			} else {
				System.out.println("Enter valid amount");
				
			}
		} else {
			System.out.println("Kindly enter correct pin");
		}
	}

}

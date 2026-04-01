package exceptionhandling;

public class Starter {
//	void div() throws ArithmeticException {
		void div() throws Exception {
		int[] arr = {1,2,3,45,90};
		try {
			System.out.println(10/0);
//			System.out.println(arr[9]);
			// you can catch multipe type of Exception using | operator , this is included after JAVA 7
		}catch(ArithmeticException  | ArrayIndexOutOfBoundsException e) {
			System.out.println("Error aa gya oye");
			throw e; // throw exception break{ catch }and goes to main 
		}catch(Exception e){
			System.out.println("GENERAL ERROR");
		}finally {
			System.out.println("HIIII");
		}// finally will run no matter what before program terminates
	}
	public static void main(String args[]) {
		Starter d1 = new Starter();
		
		// it is not mandotary to handle the exception if it throws Run time exception (Uncheked exception);
//		try {
//			d1.div(); 
//		}catch(Exception e){
//			System.out.println("Error in div and catched by main");
//		}
		
//		CustomException ce1 = new CustomException("SATYAM");
		
		BankAccount a1 = new BankAccount();
		a1.showBalance();
		a1.deposit(2000);
		a1.showBalance();
		try {
			a1.withdraw(3000);
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}
}

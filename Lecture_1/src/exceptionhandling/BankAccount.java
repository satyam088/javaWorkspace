package exceptionhandling;

public class BankAccount {
	double balance;
	BankAccount(){
		balance =  500;
	}
	 void deposit(double amt){
		balance+=amt;
	}
	 void withdraw(double amt) throws CustomException{
		 if(balance-amt<500) {
			 throw new CustomException("Insufficent Balance");
		 }
			balance-=amt;
	}
	void showBalance() {
		System.out.println(balance);
	}
}

package exceptionhandling;

public class CustomException  extends Exception{  // cheked Exception
	
	public CustomException(String s){
		System.out.println(s);
	}
	
	public String toString(){
		return "Insufficent Balance h aapka";
	}
}

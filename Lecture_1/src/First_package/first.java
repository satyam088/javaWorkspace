package First_package;

public class first {
	
	first(){
		System.out.println("FORM CONSTRUCTOR");
	}
//	{
//		System.out.println("Hi");
//	}
//	static {
//		System.out.println("FROM STATIC IIB ");
//	}
	static void prn() {
		System.out.println("Hello");
	}
	public static void main(String args[]) {
		first f1 = new first();
		
		first.prn();  // only for static methdos 
		f1.prn();   // static + default or public  , but not good , if there is any static method you should call it in a static way , by using class name .
		prn(); 	// for static methods only
	}
}

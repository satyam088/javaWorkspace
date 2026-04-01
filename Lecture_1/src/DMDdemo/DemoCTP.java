package DMDdemo;
// demo for complie time polymorphism or compile time binding 
// or static binding i.e Method overloading

public class DemoCTP {
	void toPrint() {
		System.out.println("FROM PRINT 1 !.............");
	}
	void toPrint(int a , int b ) {
		System.out.println("FROM PRINT 2 !............."+a+" "+b);
	}
	void toPrint(String a , int b ) {
		System.out.println("FROM PRINT 3 !............."+a+" "+b);
	}
	public static void main(String args[]) {
		DemoCTP d1 = new DemoCTP();
		d1.toPrint(); // this will be binded with print 1 
		d1.toPrint(5, 9); // this will be binded with print 2 
		d1.toPrint("SATYAM", 0); // this will be binded with print 3 
	}
}

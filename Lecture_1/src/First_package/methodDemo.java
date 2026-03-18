package First_package;

public class methodDemo {
	private int a ;
	private int b ;
	int sum , diff , mul;
//	imp // getter or accessor method
	int  getA(){
		return this.a;
	}
	int getB(){
		return this.b;
	}
	
// imp // setter or mutator method 
	void setA(int a) {
		this.a = a;
	}
	void setB(int b) {
		this.b = b;
	}
	methodDemo add(int a , int b ){
		sum = a+b;
		return new methodDemo();
	}
	int sub(int a , int b ) {
		diff = a-b ;
		return diff;
	}
	int mul() {
		mul = a*b;
		return mul;
	}
	
}

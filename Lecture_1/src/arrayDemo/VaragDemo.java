package arrayDemo;

public class VaragDemo {
	
	void printSum(int... arr) { // ellipsis
		for(int i : arr) {
			System.out.print(i+" ");
		}
	}
	public static void main(String[] args){
		VaragDemo vd1 = new VaragDemo();
		vd1.printSum(1,2,3);
	}
}

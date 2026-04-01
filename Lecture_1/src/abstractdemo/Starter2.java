package abstractdemo;

public class Starter2 {
	public static void main(String[] args) {
		Figure a = new Rectangle(12.0 , 13.0);
		System.out.println(a.calculateArea());
		Figure b = new Triangle(12.0 , 13.0);
		System.out.println(b.calculateArea());
		a.prn();
	}
}

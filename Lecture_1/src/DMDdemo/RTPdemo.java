package DMDdemo;

public class RTPdemo {
	public static void main(String args[]) {
		RTPbase b1 = new RTPbase();
		RTPderive1 d1 = new RTPderive1();
		RTPderive1 d2 = new RTPderive1();
		b1.toPrint(1,2);
		d1.toPrint(1,2);
		d2.toPrint(1,2);
		System.out.println(b1.name +" " +d1.name +" "+d2.name);
		RTPbase b2;
		b2 = d1 ;
		System.out.println(b2.name);
		b2.toPrint(12,12);
		b2 = d2 ;
		System.out.println(b2.name);
		b2.toPrint(12,12);
		
		// Dynamic method dispatch only dispatch methods not states 
		
	}
}

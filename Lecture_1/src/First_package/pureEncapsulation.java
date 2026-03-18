package First_package;

public class pureEncapsulation {	
	public static void main(String args[]) {
		methodDemo md = new methodDemo();
		md.setA(10);
		md.setB(20);
		System.out.println(md.add(4,6).sum);
		System.out.println(md.sub(4,6));
		System.out.println(md.mul());
		
//		String s1 = "Hello";
//		String s2 = "Hello";
//		String s3 = "Hello";
//		System.out.println(s1.hashCode());
//		System.out.println(s2.hashCode());
//		System.out.println(s3.hashCode());
//		s2 = "hi";
//		System.out.println(s1.hashCode());
//		System.out.println(s2.hashCode());
//		System.out.println(s3.hashCode());
		
	}
}

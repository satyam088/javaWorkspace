package StringDemo;

public class StringDemo {
	public static void main(String args[]) {
		char[] a = {'1','b','c'};
		byte[] b = {97,98,99};
		String s1 = "Hello";   // SCP
		String s2 = new String("Hello"); // Heap
		String s3 = new String(a); // Heap
		String s4 = new String(b);  // HEap
		String s5 = "hello";    // SCP
		String s6 = new String("hello");
//		System.out.println(s5.equals(s6));
//		System.out.println(s3.equals(s4));
		String s7 = s1;
//		System.out.println(s1==s7);   // true , refer same hashcode
//		System.out.println(s1.equals(s7));
		s1 = "Hello India";
		s7 = "Bye";
//		System.out.println(s1);
		String s8 = s5 + "Bye";
//		System.out.println("Hello"+1+2+3);// Hello123
//		System.out.println(1+2+3+"Hello");// 6Hello
//		System.out.println(1+2+"Hello"+3); // 3Hello3
//		System.out.println("Hello"+1+2+3+"Bye"); // Hello123Bye
		
		StringBuffer sb1 = new StringBuffer("Hello");
		StringBuffer sb2 = new StringBuffer("Bye");
		StringBuffer sb3 = sb1.append(" India");
		StringBuffer sb4 = sb1.append(sb3);
//		System.out.println(sb1.equals(sb3)); // true
//		System.out.println(sb1 == sb3);  
//		System.out.println(sb1);
//		System.out.println(sb3);
//		System.out.println(sb4);
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}

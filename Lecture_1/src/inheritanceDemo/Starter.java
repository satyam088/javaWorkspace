package inheritanceDemo;

public class Starter {
	public static void main(String agrs[]) {
//		Employee e = new Employee(123 , "Satyam" , "Etw" , 234567, 1234556);
//		System.out.println(e.Ename);
//		e.toWork();
//		Teacher t1 = new Teacher(123 , "Sheetal" , "Etw" , 234567, 1234556);
//		System.out.println(t1.Ename);
//		t1.toWork();
//		t1.toTeach();
		Employee g1 = new Gardner(123 , "Shubham" , "Etw" , 234567, 1234556);
		System.out.println(g1.Ename);
		g1.toWork();
		
//		g1.toPlant();
//		PhysicsTeacher pt1 = new PhysicsTeacher(123 , "Shubham" , "Etw" , 234567, 1234556);
//		System.out.println(pt1.Ename);
//		pt1.toWork();
////		pt1.teachPhysics();
		
	}
}

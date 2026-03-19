package inheritanceDemo;

public class PhysicsTeacher extends Teacher {

	PhysicsTeacher(int Eid, String Ename, String Eadd, long Eph, long Esalary) {
		super(Eid, Ename, Eadd, Eph, Esalary);
	}
	void teachPhysics(){
		System.out.println(Ename + " is Teaching physics.");
	}
	void toWork() {
		System.out.println("Physics Teacher is teaching...");
		super.toWork();
	}
}

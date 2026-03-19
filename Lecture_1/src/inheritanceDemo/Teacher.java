package inheritanceDemo;

public class Teacher extends Employee{

	Teacher(int Eid, String Ename, String Eadd, long Eph, long Esalary) {
		super(Eid, Ename, Eadd, Eph, Esalary);
	}
	void toTeach() {
		System.out.println(Ename + " is Doing teaching job");
	}
	void toWork() {
		System.out.println("Teacher is teaching...");
	}
	
}

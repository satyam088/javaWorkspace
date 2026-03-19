package inheritanceDemo;

public class Gardner  extends Employee{

	Gardner(int Eid, String Ename, String Eadd, long Eph, long Esalary) {
		super(Eid, Ename, Eadd, Eph, Esalary);
	}
	void toPlant() {
		System.out.println(Ename + " is planting trees");
	}
	void toWork() {
		System.out.println("Gardner is planting...");
	}
}

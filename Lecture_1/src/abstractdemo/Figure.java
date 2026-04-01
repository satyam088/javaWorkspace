package abstractdemo;

abstract public class Figure {
	double val1 ;
	double val2;
	Figure(double a , double b ){
		val1 = a ; val2 = b;
	}
	abstract double calculateArea() ;
	final void prn() {
		System.out.println("PRN FROM _ FIGURE CLASS");
	} /// we cannot override this method because is is declared using final
}

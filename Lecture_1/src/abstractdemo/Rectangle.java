package abstractdemo;

public class Rectangle extends Figure {
	Rectangle(double a , double b){
		super(a,b);
	}
	double calculateArea() {
		return val1*val2;
	}
	
}

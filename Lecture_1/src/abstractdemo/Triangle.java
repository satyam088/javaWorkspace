package abstractdemo;

public class Triangle extends Figure {
	Triangle(double a , double b){
		super(a,b);
	}
	double calculateArea() {
		return val1*val2/2;
	}
}

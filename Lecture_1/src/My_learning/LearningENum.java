package My_learning;

enum mobile{
	APPLE,SAMSUNG,HTC;
	// semi colon is not necessary. 
}
public class LearningENum {
	// ENum in JAVA is not same as C and C++;
	public static void main(String args[]) {
		System.out.println(mobile.APPLE instanceof Enum);
	}
}

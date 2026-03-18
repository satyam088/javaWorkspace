package arrayDemo;

public class VariableDArray {
	int[][] temp1 = new int[3][];   // variable dimension array or jagged array;
	public static void main(String[] args){
		VariableDArray arr = new VariableDArray();
		arr.temp1[0] = new int[4];
		arr.temp1[1] = new int[6];
		arr.temp1[2] = new int[2];
		for(int i = 0 ; i<arr.temp1.length;i++) {
			for(int j = 0 ; j<arr.temp1[i].length;j++) {
				arr.temp1[i][j]=i+9;
			}
		}
		for(int i = 0 ; i<arr.temp1.length;i++) {
			for(int j = 0 ; j<arr.temp1[i].length;j++) {
				System.out.print(arr.temp1[i][j]);
			}
			System.out.println();
		}
	}
}

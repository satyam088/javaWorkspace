package arrayDemo;

public class TwoDArray {
	int temp = 5 ;
	int[][] arr = new int[5][5];
	int[][] arr2 = {{1,2,3,4,5},{6,7,8,9,10}};
	
	public static void main(String[] args){
		TwoDArray od2 = new TwoDArray();
		for(int[] i :od2.arr) {
			for(int j : i) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		for(int[] i :od2.arr2) {
			for(int j : i) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
}
}

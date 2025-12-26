package Pratice;

public class TwoDArray {
 public static void main(String[] args) {
	
	 int twoDarray[][] = {
			 {1,2,3},
			 {4,5,6},
			 {7,8,9}
	 };
	 
	 System.out.println(twoDarray[2][2]);
	 
	 for(int i=0;i<twoDarray.length;i++) {
		 for(int j=0;j<twoDarray[i].length;j++) {
			 System.out.println("Element Form Row :-"+i+"column :-"+twoDarray[i][j]);
		 }
	 }
}
}

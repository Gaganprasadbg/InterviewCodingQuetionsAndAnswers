package Qustions;

public class FibonaciiSeries {

	public static void main(String[] args) {
		
		int first = 0;
		int second=1;
		
		System.out.print(first+","+second+",");
		for(int i=0;i<=5;i++) {
			int temp=first+second;
			first=second;
			second=temp;
			
			System.out.print(temp+",");
		}
	}
}

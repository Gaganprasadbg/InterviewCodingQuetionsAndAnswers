package Pratice;

public class FibonachiSeries {

	public static void main(String args[]) {
		
		int n = 10;
		int firstNum = 1;
		int secondNum = 1;
		int third =0;
		
		System.out.print(firstNum+", "+secondNum+", ");//1,1,2
		for(int i=0;i<=n;i++) {
			int total = firstNum+secondNum;
			third=total;
			firstNum=secondNum;
			secondNum=total;
			System.out.print(third+", ");
		}
	}
}

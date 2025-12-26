package codeSignal;

public class IntigerCount {

	public static void main(String[] args) {
		
		int num=123456;
		
		int integerCount=0;
		while(num>0) {
			integerCount++;
			num=num/10;
			
		}
		System.out.println(integerCount);
	}
}

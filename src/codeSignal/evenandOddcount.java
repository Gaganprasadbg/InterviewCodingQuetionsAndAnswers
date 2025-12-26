package codeSignal;

public class evenandOddcount {

	public static void main(String[] args) {
		int num = 1324;
		int oddcount=0;
		int evenCount= 0;
		
		while(num>0) {
			int rem=num%10;
			if(rem%2==0) {
				evenCount++;
			}else {
				oddcount++;
			}
			num=num/10;
		}
		System.out.println("Even --> "+evenCount);
		System.out.println("OddCount -->"+oddcount);
	}
}

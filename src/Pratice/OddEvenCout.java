package Pratice;

public class OddEvenCout {

	public static void main(String[] args) {
		int num = 123456;
		int oddCount = 0;
		int evenCount = 0;
		
		while(num>0) {
			int rem = num%10;
			if(rem%2==0) {
				evenCount++;
			}else {
				oddCount++;
			}
			num=num/10;
		}
		
		System.out.println("Odd Count :- " + oddCount);
		System.out.println("Even Count :- "+ evenCount);
	}
}

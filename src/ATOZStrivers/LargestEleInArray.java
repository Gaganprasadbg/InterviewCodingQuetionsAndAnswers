package ATOZStrivers;

public class LargestEleInArray {

	public static void main(String[] args) {
		int nums[] = {3, 3, 0, 99, -40};
		int largest=0;
		for(int num:nums) {
			if(num>largest) {
				largest=num;
			}
		}
		System.out.println(largest);
	}
}

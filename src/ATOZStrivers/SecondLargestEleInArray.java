package ATOZStrivers;

import java.util.PriorityQueue;
import java.util.Queue;

public class SecondLargestEleInArray {

	public static void main(String[] args) {
		int nums[] = {8, 8, 7, 6, 5};
		int largest=0;
		int secLargest = 0;
		int thirdLrgest=0;
		
		for(int num:nums) {
			if(num>largest) {
				largest=num;
			}else if(num > secLargest && num != largest) {
				secLargest=num;
			}else if(num>thirdLrgest && (num != secLargest && num != largest)) {
				thirdLrgest=num;
			}
		}
		
		Queue<Integer> q= new PriorityQueue<Integer>();
		q.add(nums[0]);
		q.add(nums[1]);
		
		System.out.println(largest);
		System.out.println(secLargest);
		System.out.println(thirdLrgest);
	}
}

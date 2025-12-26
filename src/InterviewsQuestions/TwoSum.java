package InterviewsQuestions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) {
		System.out.println(Arrays.toString(twoSum()));
	}
	
	public static int[] twoSum() {
		int nums[] = {1, 6, 2, 10, 3};
		int target = 7;
		Map<Integer,Integer> mpp=new HashMap();
		for(int i=0;i<nums.length;i++) {
			int currentEle=nums[i];
			int more=target-currentEle;
			if(mpp.containsKey(more)) {
				return new int[]{mpp.get(more),i};
			}
			mpp.put(currentEle,i);
		}
		return new int[]{};
	}
}

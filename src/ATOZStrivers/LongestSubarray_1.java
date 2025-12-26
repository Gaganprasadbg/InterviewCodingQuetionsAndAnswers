package ATOZStrivers;

import java.util.HashMap;
import java.util.Map;

public class LongestSubarray_1 {

	public static void main(String[] args) {
		
		int a[] = { -1, 1,2,2,3,1,2,1,1,1};
		int k=3;
		int sum =0;
		int maxLen=0;
		
		Map<Integer,Integer> m=new HashMap<Integer,Integer>();//to store sum and index 
		
		for(int i=0;i<a.length;i++) {
			
			sum=sum+a[i];//finding total based on ittiration
			
			if(sum == k) {//here will check if sum is same as k value, will go inside and get max number bw
				if(i+1>maxLen) {//current index+1 and maxLen
					maxLen=i+1;
				}
			}
			
			int rem=sum-k; //if sum is exceeding k value, then we need to find previously do we have any 
			//number with sum-k if we have then we will get the value of it and will minus it with i to find length of
			//that sub array because if
			
			if(m.containsKey(rem)) {
				int subLen=i-m.get(rem);
				if(subLen>maxLen) {
					maxLen=subLen;
				}
			}
			
			if(!m.containsKey(sum)) {
				m.put(sum, i);
			}
			
		}
		
		System.out.println(maxLen);
	}
}

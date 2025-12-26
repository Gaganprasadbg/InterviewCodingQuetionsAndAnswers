package Akami;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Sample {

	public static void main(String[] args) {
		
		int arr[] = {-1,2,3,5,4,7,6,8};
		int target = 5;
		System.out.println(findTwoNum(arr,target));
		
		String str = "abcbb";
		int left = 0;
		int maxLen=0;
		int startIndex=0;
		Map<Character,Integer> mpp = new HashMap<Character,Integer>();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			
			if(mpp.containsKey(ch)) {
				int lastSeen = mpp.get(ch);
				if(lastSeen>=left) {
					left=lastSeen+1;
				}
			}
			
			mpp.put(ch, i);
			int maxWindow = i-left;
			if(maxWindow>maxLen) {
				maxLen=maxWindow+1;
				startIndex=left;
			}
		}
		System.out.println("substring without :- "+str.substring(startIndex,startIndex+maxLen));
	}
	
	static Map<Integer, List<Integer>> findTwoNum(int arr[],int tar) {
		
		Map<Integer,Integer> mp = new HashMap<Integer,Integer>();
		Map<Integer, List<Integer>> li= new HashMap<Integer,List<Integer>>();
		
		int index=0;
		for(int i=0;i<arr.length;i++) {
			
			int rem = tar - arr[i];
			if(mp.containsKey(rem)) {
				List<Integer> rt = li.getOrDefault(index,new ArrayList());
				rt.add(mp.get(rem));
				rt.add(i);
				li.put(index, rt);
				index++;
			}
			
			mp.put(arr[i],i);
		}
		
		return li;
	}
	
	
}

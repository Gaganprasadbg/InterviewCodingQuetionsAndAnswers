package Pratice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LSEGIntProblem {

	public static void main(String[] args) {
		 int[] input = {1, 2, 2, 3, 3, 4, 4, 4, 5,5,5, 6, 6, 6, 6, 6, 6, 6};

	        
	        Map<Integer, Integer> freqMap = new HashMap<>();
	        for (int num : input) {
	            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
	        }
	        Map<Integer,List<Integer>> groupedMap= new HashMap<Integer,List<Integer>>();
	        for(Map.Entry<Integer,Integer> mapSet : freqMap.entrySet()) {
	        	int key = mapSet.getKey();
	        	int freq= mapSet.getValue();
	        	
	        	List<Integer> repeatedTime = groupedMap.getOrDefault(freq,new ArrayList<Integer>());
	        	for(int i=0;i<freq;i++) {
	        		repeatedTime.add(key);
	        	}
	        	groupedMap.put(freq, repeatedTime);
	      }
	        System.out.println(groupedMap);

	}
}

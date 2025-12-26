package Pratice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupingNumbers {

	public static void main(String[] args) {
		
		int numArr[] = {1,2,2,1,4,5,5,5,6,6,7,7,7,7,7,9,9,9,9,9,9,2};
		
		Map<Integer,List<Integer>> m = new HashMap<Integer,List<Integer>>();
		
		for(int i = 0; i<numArr.length; i++) {
			
			if(!m.containsKey(numArr[i])) {
				m.put(numArr[i],new ArrayList<Integer>());
			}
			m.get(numArr[i]).add(numArr[i]);
		}
		
		System.out.println("Map Data :- "+ m);
	}
}

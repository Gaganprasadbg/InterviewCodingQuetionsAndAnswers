package ATOZStriverString;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortCharactersByFrequency {

//	Input: s = "tree"
//			Output: "eert"
//			Explanation: 'e' appears twice while 'r' and 't' both appear once.
//			So 'e' must appear before both 'r' and 't'. Therefore "eetr" is also a valid answer.
	
	public static void main(String[] args) {
		
		String s="tree";
		StringBuilder sb= new StringBuilder();
		
		Map<Character,Integer> freq=new HashMap<Character,Integer>();
		for(char ch:s.toCharArray()) {
			freq.put(ch,freq.getOrDefault(ch, 0)+1);
		}
		
		System.out.println("after adding data to map :- "+freq);
		
		List<Map.Entry<Character,Integer>> mapList = new ArrayList(freq.entrySet());
		mapList.sort((a,b) -> b.getValue() - a.getValue());
		//(a,b) -> b.getValue() - a.getValue() Lambada Expression 
		//it's short hand way to write expessinon
		System.out.println("Sorted Array List :- "+mapList);
		
		for(Map.Entry<Character, Integer> entry : mapList) {
			char ch=entry.getKey();
			int chFreq=entry.getValue();
			for(int i=0;i<chFreq;i++) {
				sb.append(ch);
			}
		}
		System.out.println("Out Put :- "+sb);
	}
}

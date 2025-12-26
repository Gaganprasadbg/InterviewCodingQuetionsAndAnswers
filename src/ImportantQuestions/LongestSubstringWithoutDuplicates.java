package ImportantQuestions;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutDuplicates {

	public static void main(String[] args) {
		System.out.println(longestSubstring("abba"));
		
	}
	
	public static int longestSubstring(String s) {
		int maxLen=0;
		int left=0;
		int startIndex=0;
		Map<Character,Integer> m=new HashMap();
		for(int right=0;right<s.length();right++) {
			char ch=s.charAt(right);
			
			if(m.containsKey(ch)) {
				int lastSeen=m.get(ch);
				if(lastSeen>=left) {
					left=lastSeen+1;
				}
			}
			m.put(ch, right);
			int windowSize=right-left+1;
			if(windowSize>maxLen) {
				maxLen=windowSize;
				startIndex=left;
			}
		}
		System.out.println("Longest Substring :- "+s.substring(startIndex,startIndex+maxLen));
		return maxLen;
	}
}

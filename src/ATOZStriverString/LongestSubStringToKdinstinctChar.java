package ATOZStriverString;

import java.util.HashMap;
import java.util.Map;

public class LongestSubStringToKdinstinctChar {
  //Basically what question is asking is they will give one string and k value something so here what is expected 
	//if k=2
	//now u should return howmany substring u can create from that string with 2 unique character 
	public static void main(String[] args) {
		
		String word = "igigee";
		int k = 2;
		int n=word.length()-1;
		int left=0;
		int right=0;
		int maxLen=0;
		Map<Character,Integer> hmap=new HashMap();
		while(right<n) {
			hmap.put(word.charAt(right),hmap.getOrDefault(word.charAt(right),0)+1);
			System.out.println(hmap);
			if(hmap.size() <= k) {
				maxLen++;
				right++;
			}else {
				int leftCount=hmap.get(word.charAt(left));
				hmap.remove(word.charAt(left));
				left=leftCount-1;
			}
		}
		System.out.println(maxLen);
	}
}

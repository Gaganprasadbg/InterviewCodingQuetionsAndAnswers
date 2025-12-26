package ATOZStriverString;

import java.util.HashMap;
import java.util.Map;

public class Anagrams {

	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "silent";
		
		Map<Character,Integer> m1= new HashMap();
		Map<Character,Integer> m2= new HashMap();
		
		for(char ch:s1.toCharArray()) {
			m1.put(ch, m1.getOrDefault(ch, 0)+1);
		}
		System.out.println("First Map :- "+m1);
		
		for(char ch:s2.toCharArray()) {
			m2.put(ch, m2.getOrDefault(ch, 0)+1);
		}
		System.out.println("Second Map :- "+m2);
		
		System.out.println("Is Both S1 and S2 string are Anagram :- "+m1.equals(m2));
	}
}

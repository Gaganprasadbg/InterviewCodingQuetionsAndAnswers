package ATOZStriverString;

import java.util.HashMap;
import java.util.Map;

public class IsomorphicString_1 {

	//What is isomorphic string:
	//example string s1="adda", string s2="eggr"
	/*-- one char of string s1(means first char of s1 = 'a') should not be mapped with "other" char character of other string
	 * once it mapped to one char like first time 'a' mapped-> 'e' then if last char 'a' from string s1 should not be mapped to last char
	 * 'r' from other char 
	 * 
	 */
	public static void main(String[] args) {
		String s1="add";
		String s2="egg";
		boolean flag=true;
		
		Map<Character,Character> m1=new HashMap();
		Map<Character,Character> m2=new HashMap();
		if(s1.length()==s2.length()) {
			System.out.println("Lenght are same moving foward");
		}
		
		for(int i=0;i<s1.length();i++) {
			char ch1=s1.charAt(i);
			char ch2=s2.charAt(i);
			
			if(m1.containsKey(ch1)) {
				if(m1.get(ch1) !=ch2) {
					flag=false;
					break;
				}
			}
			m1.put(ch1, ch2);
			
			if(m2.containsKey(ch2)) {
				if(m2.get(ch2) != ch1) {
					flag=false;
					break;
				}
			}
			m2.put(ch2, ch1);
		}
		
//		for(int i=0;i<s1.length();i++) {
//			char ch1=s1.charAt(i);
//			char ch2=s2.charAt(i);
//			
//			if(m1.getOrDefault(ch1, ch2) != ch2 || m2.getOrDefault(ch2,ch1) != ch1) {
//				flag=false;
//				break;
//			}
//			m1.put(ch1, ch2);
//			m2.put(ch2, ch1);
//		}
		System.out.println(flag);
	}
}

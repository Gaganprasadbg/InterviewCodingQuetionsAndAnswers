package m2;

import java.util.HashMap;
import java.util.Map;

public class IsomorphicString_2 {

	public static void main(String[] args) {
		String pattern = "abba";
		String s = "dog cat cat dog";
		String str[]=s.split(" ");
		boolean flag=true;
		if(pattern.length()==str.length) {
			flag=true;
			System.out.println("Length same so moving foward");
		}
		
		Map<Character,String> m1=new HashMap();
		Map<String,Character> m2 = new HashMap();
		
 		for(int i=0;i<pattern.length();i++) {
			char ch1=pattern.charAt(i);
			String word=str[i];
			
			if(m1.containsKey(ch1)) {
				if(!m1.get(ch1).equals(word)) {
					flag=false;
					break;
				}
			}
			m1.put(ch1, word);
			if(m2.containsKey(word)) {
				if(m2.get(word) != ch1) {
					flag=false;
					break;
				}
			}
			m2.put(word, ch1);
		}
 		System.out.println(flag);

	}
}

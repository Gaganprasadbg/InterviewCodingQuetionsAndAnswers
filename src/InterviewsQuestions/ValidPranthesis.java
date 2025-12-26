package InterviewsQuestions;

import java.util.ArrayList;
import java.util.List;

public class ValidPranthesis {

	public static void main(String[] args) {
		
		String s = "{}()[]";
		List<Character> v = new ArrayList();
		
		for(char ch:s.toCharArray()) {
			if(ch == '{' || ch == '(' || ch == '[') {
				v.add(ch);
			}else {
				if(v.isEmpty()) {
					System.out.println("No Valid");
					break;
				}
				char top = v.get(v.size()-1);
				if((ch == '}' && top != '{') || (ch == ')' && top != '(') || (ch == ']' && top != '[')) {
					System.out.println("Not Valid");
					break;
				}
				v.remove(v.size()-1);
			}
		}
		System.out.println(v.isEmpty());
	}
}

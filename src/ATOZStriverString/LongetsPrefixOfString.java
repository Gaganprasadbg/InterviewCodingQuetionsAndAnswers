package ATOZStriverString;

import java.util.Arrays;

public class LongetsPrefixOfString {
	
	public static void main(String[] args) {
		String str[] = {"cluue","club","cluua"};
		
		Arrays.sort(str);
		System.out.println("After Sorting Array :- "+Arrays.toString(str));
		String firstStr=str[0];
		String lastStr=str[str.length-1];
		String prefix="";
		for(int i=0;i<=firstStr.length();i++) {
			if(firstStr.charAt(i) != lastStr.charAt(i)) {
				break;
			}
			prefix+=firstStr.charAt(i);
		}
		
		System.out.println(prefix);
	}
}

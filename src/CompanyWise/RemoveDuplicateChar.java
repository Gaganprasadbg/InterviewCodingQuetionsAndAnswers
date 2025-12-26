package CompanyWise;

public class RemoveDuplicateChar {

	public static void main(String[] args) {
		String str="aabccddsee";
		String result="";
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(!result.contains(String.valueOf(ch))) {
				result+=ch;
			}
		}
		System.out.println("Without string builder using extra space :- "+result);
	}
}

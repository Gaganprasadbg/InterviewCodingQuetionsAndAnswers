package ATOZStriverString;

public class RemoveOuterMostParanthesies {

	public static void main(String[] args) {
		
		String str="(()())(()()())";
		
		int counter=0;
		String ans="";
		
		for(int i=0;i<str.length();i++) {
			char ch= str.charAt(i);
			if(ch == ')') {
				counter--;
			}
			if(counter !=0) {
				ans=ans+ch;
			}
			
			if(ch == '(') {
				counter++;
			}
		}
		
		System.out.println(ans);
	}
}

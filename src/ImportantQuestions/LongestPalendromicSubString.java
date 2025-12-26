package ImportantQuestions;

public class LongestPalendromicSubString {

	public static void main(String[] args) {
		System.out.println(longestPalindrome("cbbd"));
	}
	
	public static int expandFromCenter(String s,int left,int right) {
		while(left>=0 && right <s.length() && s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}
		return right-left-1;
	}
	
	public static String longestPalindrome(String s) {
		int end=0;
		int start=0;
		for(int i=0;i<s.length();i++) {
			int len1=expandFromCenter(s,i,i);// for odd index
			int len2=expandFromCenter(s,i,i+1); //for even index
			
			int len=(len1>len2)? len1:len2;
			
			if(len>end-start) {
				start=i-(len-1)/2;
				end=i+len/2;
			}
		}
		return s.substring(start,end+1);
	}
}

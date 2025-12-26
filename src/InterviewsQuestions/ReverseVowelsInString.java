package InterviewsQuestions;

public class ReverseVowelsInString {

	public static void main(String[] args) {
//		String str = "Hello";
		StringBuilder str=new StringBuilder("Hello");
		String ovewls="AEIOUaeiou";
		int left=0;
		int right=str.length()-1;
		
		while(left<right) {
			if(ovewls.indexOf(str.charAt(left)) ==-1) {
				left++;
			}else if(ovewls.indexOf(str.charAt(right)) == -1) {
				right--;
			}else {
				char temp=str.charAt(left);
				str.setCharAt(left, str.charAt(right));
				str.setCharAt(right, temp);
				left++;
				right--;
			}
		}
		
		System.out.println(str);
	}
}

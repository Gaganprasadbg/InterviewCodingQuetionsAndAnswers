package ATOZStriverString;

public class ReverseWordsInString {
//	Example 1:
//		Input: s=”this is an amazing program”
//		Output: “program amazing an is this”
	
	public static void main(String[] args) {
		String s="this is an amazing program";
		
		String arr[] = s.split(" ");
		String rev="";
		
		for(int i=arr.length-1;i>=0;i--) {
			rev+=arr[i] +" ";
		}
		System.out.println(rev);
	}

}

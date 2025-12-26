package ATOZStriverString;

public class FindLargestOddNumberInString {

	//Largest odd number in a string” = the longest left-side substring that ends with an odd digit.
//	Why we normally travel from the back?
//	When you travel from the back, you immediately find the last odd digit and cut there.
//	That saves work, because the largest odd number always ends at the last odd digit.
	
//	👉 So "9123" is the answer, whether you travel from the front or back.
//	But from the back, you don’t need to test every substring—you just stop at the first odd you meet.
	public static void main(String[] args) {
		String num="9123246818";
		String subString="";
		for(int i=num.length()-1;i>=0;i--) {
//			Why subtract '0'?
//					'0' = 48
//					'3' = 51
//			Now:'3' - '0' = 51 - 48 = 3   ✅ (the actual integer 3)
//			This is how we convert a digit character into its numeric value.
			if((num.charAt(i) -'0')%2 == 1 ) {
				subString=num.substring(0,i+1);
				break;
			}
		}
		System.out.println(subString);
	}
}

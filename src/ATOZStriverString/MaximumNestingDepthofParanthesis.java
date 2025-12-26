package ATOZStriverString;

public class MaximumNestingDepthofParanthesis {

//	Input: s = "(1+(2*3)+((8)/4))+1"
//	Output: 3
//	Explanation:
//	Digit 8 is inside of 3 nested parentheses in the string.
	
	public static void main(String[] args) {
		String str="(1+(2*3)+((8)/4))+1";
		int count =0;
		int maxCount=0;
		for(char ch:str.toCharArray()) {
			if(ch == '(') {
				count++;
			}
			if(ch == ')') {
				count--;
			}
			
			if(count>maxCount) {
				maxCount=count;
			}
		}
		

		System.out.println(maxCount);
	}
}

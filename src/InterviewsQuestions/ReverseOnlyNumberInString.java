package InterviewsQuestions;

public class ReverseOnlyNumberInString {

	static boolean isNumber(String str){
		try {
			int num = Integer.parseInt(str);
			System.out.println(num);
			return true;
		}catch(NumberFormatException e) {
			System.out.println(e);
			return false;
		}
	}
	public static void main(String[] args) {
		
		String str = "Java is Prgm lang in 2013 but i am not sure by the 2030";
		String strArr[] = str.split(" ");
		String revStr = "";
		

		for(String partStr : strArr) {
			if(isNumber(partStr)) {
				String rev="";
				for(int i=partStr.length()-1;i>=0;i--) {
					rev=rev+partStr.charAt(i);
				}
				revStr=revStr+rev;
			}else {
				revStr=revStr+partStr+" ";
			}
		}
		
		System.out.println("final String:-"+revStr);
			
			
	}
}

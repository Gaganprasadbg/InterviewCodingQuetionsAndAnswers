package Qustions;

public class ReverseString {

	public static void main(String[] args) {
		
		String s = "Selenium";
		String rev = "";
		
		for(int i=s.length()-1;i>=0;i--) {
			
			rev=rev+s.charAt(i);
		}
		
		System.out.println(rev);
		
		
		//Using string buffer class 
//		// it is a mutable class 
//		StringBuffer Sf = new StringBuffer(s);
//		
//        System.out.println(Sf.reverse());

	}
	
	
}

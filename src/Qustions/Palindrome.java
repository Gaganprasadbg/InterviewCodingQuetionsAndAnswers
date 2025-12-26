package Qustions;

public class Palindrome {

	public static void main(String[] args) {
		 String str = "GooG";
		 String rev="";
		 
		 for(int i=str.length()-1;i>=0;i--) {
			 rev+=str.charAt(i);
		 }
		 
		 if(str.equals(rev)) {
			 System.out.println("Its a palomdrome String");
		 }
	}
}

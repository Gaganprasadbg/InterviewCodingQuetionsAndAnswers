package Qustions;

public class RemoveJunksUsingForLoop {

	public static void main(String[] args) {
		
		String s= "@#$%^&*** Lating String 01233356890";
		String result = "";
		
		for(int i=0;i<s.length()-1;i++){
			
		char c= s.charAt(i);
		
		if(Character.isLetter(c)|| Character.isDigit(c)) {
			result += c;
		}
			 
					 
		}
		
		System.out.println(result);
		

	}

}

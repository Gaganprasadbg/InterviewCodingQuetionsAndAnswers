package Qustions;

public class RemoveJunck {

	public static void main(String[] args) {
		
		String s = " @#$$$%^&*  Latin String 0123445566778989";
		
		 s =s.replaceAll("[^a-zA-Z0-9]", "");
		 System.out.println(s);

	}

}

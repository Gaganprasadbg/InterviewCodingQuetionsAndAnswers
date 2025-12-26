package Pratice;

public class OwelPresent {

	public static void main(String[] args) {
		
		String str = "Gagan".toLowerCase();
		boolean isOwelPresent = false;
		for(int i = 0; i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				isOwelPresent=true;
			}
		}
		
		System.out.println(isOwelPresent);
	}
}

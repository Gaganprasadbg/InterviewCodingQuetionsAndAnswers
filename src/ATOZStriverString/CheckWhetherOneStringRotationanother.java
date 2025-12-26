package ATOZStriverString;

public class CheckWhetherOneStringRotationanother {

//	check whether one string is a rotation of another
	
	public static void main(String[] args) {
		
		String s1 = "abcd";
		String s2 = "dabc";
		System.out.println("Is S1 Is rotation of s2 :- "+isRotation(s1,s2));
	}
	
	public static boolean isRotation(String s1,String s2) {
		
		if(s1.length() != s2.length()) {
			return false;
		}
		
		for(int i=0;i<s1.length();i++) {
			
			String rotated = s1.substring(i)+s1.substring(0,i);
			System.out.println(rotated);
			if(rotated.equals(s2)) {
				return true;
			}
		}
		return false;
	}
}

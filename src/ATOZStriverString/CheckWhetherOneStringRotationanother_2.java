package ATOZStriverString;

public class CheckWhetherOneStringRotationanother_2 {

	public static void main(String[] args) {
		String s1="abcd";
		String s2="bcda";
		
		System.out.println("is s1 is rotation of s2 :- "+isRotation(s1, s2));
	}
	
	public static boolean isRotation(String s1,String s2) {
		
		if(s1.length() != s2.length()) {
			return false;
		}
		
		String concat=s1+s2;
		return concat.contains(s1);
	}
}

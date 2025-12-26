package Qustions;

public class SubstringSub {

	public static void main(String args[]) {
		
		String s="GaganisagoodBoy";
		String sstr="agoo";
		int start=0;
		int end=0;
		
		for(int i = 0;i<=s.length()-sstr.length();i++) {
			if(s.substring(i,sstr.length()+i).equals(sstr)) {
				start=i;
				end = i+sstr.length();
			}
		}
		
		System.out.println(start+" - > " + end);
	}
}

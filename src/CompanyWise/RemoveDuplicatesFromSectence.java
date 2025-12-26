package CompanyWise;

public class RemoveDuplicatesFromSectence {

	public static void main(String args[]) {
		
		String str ="My name is Khan";
		//out put ="My nae is Kh"
		String rvm="";
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(!rvm.toLowerCase().contains(String.valueOf(Character.toLowerCase(ch))) || ch == ' ') {
				rvm+=ch;
			}
		}
		
		System.out.println(rvm);
	}
}

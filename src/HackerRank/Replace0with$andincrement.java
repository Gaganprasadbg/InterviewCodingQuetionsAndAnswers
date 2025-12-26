package HackerRank;

public class Replace0with$andincrement {

	public static void main(String[] args) {
		//input ="Go To joho"
		//outPut = "G$ T$$ J$$$H$$$$
		String s="Go To Joho";
		String replacedString="";
		int dolarCount=0;
		
		for(int i=0;i<=s.length()-1;i++) {
			if(s.charAt(i)=='o') {
				dolarCount++;
				for(int j=0;j<dolarCount;j++) {
					replacedString+="$";
				}
			}else {
				replacedString+=s.charAt(i);
			}
		}
		
		System.out.println(replacedString);
	}
	
}

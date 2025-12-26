package ATOZStriverString;

public class LongestPrefixWithoutSorrting {

	public static void main(String[] args) {
		
		String str[] = {"cluue","club","cluua"};
		String prefix="";
		String firstEle=str[0];
		
		for(int i=1;i<str.length;i++) {
			while(str[i].indexOf(firstEle) !=0) {
				firstEle= firstEle.substring(0,firstEle.length()-1);
				prefix=firstEle;
			}
			prefix=firstEle;
		}
		
		System.out.println(prefix);
	}
}

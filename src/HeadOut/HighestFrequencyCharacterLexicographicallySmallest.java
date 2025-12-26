package HeadOut;

import java.util.HashMap;
import java.util.Map;

public class HighestFrequencyCharacterLexicographicallySmallest {

	public static void main(String[] args) {
		String str="zzraa";
		int maxCount=0;
		char ans=str.charAt(0);
		Map<Character,Integer> mpp=new HashMap<Character,Integer>();
		
		for(char ch:str.toCharArray()) {
			int count = mpp.getOrDefault(ch, 0)+1;
			mpp.put(ch, count);
			
			if(count>maxCount) {
				maxCount=count;
				ans=ch;
			}else if(count == maxCount && ch<ans) {
				ans=ch;
			}
		}
		
		System.out.println(ans);
	}
}

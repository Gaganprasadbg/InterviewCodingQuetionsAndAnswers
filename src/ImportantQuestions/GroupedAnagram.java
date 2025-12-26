package ImportantQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupedAnagram {
	
	
	public static void main(String[] args) {
		String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
		Map<String,List<String>> map=new HashMap();
		
		for(int i=0;i<words.length;i++) {
			char arr[] = words[i].toCharArray();
			Arrays.sort(arr);
			String key=new String(arr);
			if(!map.containsKey(key)) {
				map.put(key, new ArrayList());
				
			}
			map.get(key).add(key);
		}
		
		System.out.println(map);
		
		List<List<String>> ls=new ArrayList<>(map.values());
		
		System.out.println("After List :-"+ls);
	}
}

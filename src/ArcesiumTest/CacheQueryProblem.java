package ArcesiumTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CacheQueryProblem {

	// Main function just to test the code
    public static void main(String[] args) {
        List<List<String>> cache_entries = Arrays.asList(
            Arrays.asList("1", "user1", "100"),
            Arrays.asList("2", "user2", "200"),
            Arrays.asList("3", "user1", "150")
        );

        List<List<String>> queries = Arrays.asList(
            Arrays.asList("user1", "1"),
            Arrays.asList("user2", "2"),
            Arrays.asList("user1", "3")
        );

        System.out.println(getQueryAnswers(cache_entries, queries));
        // Expected output: [100, 200, 150]
    }
    
    public static List<Integer> getQueryAnswers(List<List<String>> caches , List<List<String>> queries){
    	
    	Map<String,Map<String,String>> mpp=new HashMap();
    	for(List<String> entry : caches) {
    		String key=entry.get(1);
    		String timeStamp=entry.get(0);
    		String value= entry.get(2);
    		
    		mpp.putIfAbsent(key, new HashMap<>());
    		
    		mpp.get(key).put(timeStamp, value);
    	}
    	
    	List<Integer> result=new ArrayList();
    	for(List<String> li:queries) {
    		String key=li.get(0);
    		String value=li.get(1);
    		
    		String timeValue = mpp.get(key).get(value);
    		
    		result.add(Integer.parseInt(timeValue));
    	}
    	
    	return result;
    }
}

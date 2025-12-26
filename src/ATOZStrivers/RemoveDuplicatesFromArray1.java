package ATOZStrivers;

import java.util.Set;
import java.util.TreeSet;

public class RemoveDuplicatesFromArray1 {

	public static void main(String[] args) {
		int arr[] = {1,2,3,3,4,4,5,5,6};
		Set s=new TreeSet();
		
		for(int num:arr) {
			s.add(num);
		}
		
		System.out.println(s);
	}
}

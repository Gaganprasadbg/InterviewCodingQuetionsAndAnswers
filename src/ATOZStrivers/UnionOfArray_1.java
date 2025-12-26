package ATOZStrivers;

import java.util.Set;
import java.util.TreeSet;

public class UnionOfArray_1 {

	public static void main(String[] args) {
		int arr1[]= {1,2,3,4,4,5,5};
		int arr2[] = {1,2,3,3,6,7,8,8};
		
		Set s= new TreeSet();

		for(int i=0;i<arr1.length;i++) {
			s.add(arr1[i]);
		}
		
		for(int j=0;j<arr2.length;j++) {
			s.add(arr2[j]);
		}
		
		System.out.println(s);
	}
}

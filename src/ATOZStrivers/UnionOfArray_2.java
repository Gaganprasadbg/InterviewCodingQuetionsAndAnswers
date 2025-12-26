package ATOZStrivers;

import java.util.ArrayList;
import java.util.List;

public class UnionOfArray_2 {
 public static void main(String[] args) {
	
	  int n = 10, m = 7;
	  int arr1[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
	  int arr2[] = {2, 3, 4, 4, 5, 11, 12};
	  
	  int i=0;int j=0;
	  List<Integer> l= new ArrayList<Integer>();
	  
	  while(i<n && j<m) {
		  if(arr1[i] <= arr2[j]) {
			  if(l.size() == 0 || l.get(l.size()-1) != arr1[i]) {
				  l.add(arr1[i]);
			  }
			  i++;
		  }else {
			  if(l.size() ==0 || l.get(l.size()-1) != arr2[j]) {
				  l.add(arr2[j]);
			  }
			  j++;
		  }
	  }
	  
	  while(i<n) {
		  if(l.get(l.size()-1) != arr1[i]) {
			  l.add(arr1[i]);
		  }
		  i++;
	  }
	  
	  while(j<m) {
		  if(l.get(l.size()-1) != arr2[j]) {
			  l.add(arr2[j]);
		  }
		  j++;
	  }
	  System.out.println(l);
}
}

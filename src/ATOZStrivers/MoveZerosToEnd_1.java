package ATOZStrivers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MoveZerosToEnd_1 {
 public static void main(String[] args) {
	
	 int arr[]= {1,0,3,4,5,0,0,6,7};
	 int arrMoved[]=new int[arr.length];
	 List<Integer> l=new ArrayList();
	 
	 for(int i=0;i<arr.length;i++) {
		 if(arr[i]!=0) {
			 l.add(arr[i]);
		 }
	 }
	 
	 for(int j=0;j<arr.length;j++) {
		 if(j<l.size()) {
			 arrMoved[j]= l.get(j);
		 }else {
			 arrMoved[j]=0;
		 }
	 }
	 
	 System.out.println(Arrays.toString(arrMoved));
	 
}
}

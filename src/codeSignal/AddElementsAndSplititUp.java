package codeSignal;

import java.util.ArrayList;
import java.util.List;

public class AddElementsAndSplititUp {

	public static void main(String[] args) {
		
		int num[]= {2,9,9};
		int total=0;
		List<Integer> l=new ArrayList<Integer>();
		
		for(int i=0;i<=num.length-1;i++) {
			total=total*10+num[i];
		}
		total++;
		System.out.println("total = > "+ total);
	
		while(total>0) {
			int lastDigit= total%10;
			l.add(lastDigit);
			total=total/10;
		}
		
		System.out.println("List => " + l);
		int arr[]=new int[l.size()];
		int index=0;
		for(int j=l.size()-1;j>=0;j--) {
			arr[index]=l.get(j);
			index++;
		}
		
		for(int ele : arr) {
			System.out.print(ele+",");
		}
	}
}

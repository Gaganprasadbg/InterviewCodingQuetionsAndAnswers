package Pratice;

import java.util.ArrayList;
import java.util.List;

public class AddEleOfArrayToTotalSpltitBackArcticWolf {

	public static void main(String[] args) {
		 
		int num[]= {2,9,9};
		int total=0;
		for(int i = 0; i < num.length; i++) {
			total = total*10+num[i];
		}
		total++;
		System.out.println("Total Of Element :- "+total);
		List<Integer> l = new ArrayList();
		
		while(total > 0) {
			int rem = total%10;
			System.out.println("rem :- " +rem);
			l.add(rem);
			total = total/10;
		}
		int finalArray[] = new int[l.size()];
		int index = 0;
		for(int listEle = l.size()-1; listEle >= 0; listEle--) {
			finalArray[index] = (int) l.get(listEle);
			index++;
		}
		for(int ele : finalArray) {
			System.out.print(ele +" ,");
		}
		
		//reverse list 
		int left=0;
		int right=l.size()-1;
		while(left<right) {
			int temp=l.get(left);
			l.set(left, l.get(right));
			l.set(right, temp);
			left++;
			right--;
		}
		
		System.out.println("Reversed List :- "+l);
	}
}

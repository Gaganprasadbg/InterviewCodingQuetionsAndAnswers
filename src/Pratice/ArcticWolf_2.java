package Pratice;

import java.util.Arrays;

public class ArcticWolf_2 {

	public static void main(String[] args) {
		int input[]= {1,1,9,9,9};
		ArcticWolf_2 ar= new ArcticWolf_2();
		System.out.println(Arrays.toString(ar.plusOne(input)));
	}
	
	int[] plusOne(int arr[]) {
		for(int i=arr.length-1;i>=0;i--) {
			if(arr[i] <9) {
				arr[i]=arr[i]+1;
				return arr;
			}
			arr[i]=0;
		}
		
		int result[]=new int[arr.length+1];
		result[0]=1;
		return result;
		
	}
}

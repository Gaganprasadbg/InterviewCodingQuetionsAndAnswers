package Qustions;

import java.util.Arrays;

public class least2 {

	public static void main(String[] args) {
		int arr[]= {1,5,3,4,7};
		Arrays.sort(arr);
		int distance = arr[1]-arr[0];
		int d=0;
		for(int i =0 ; i<arr.length-1;i++) {
			d=arr[i+1]-arr[i];
			if(d<distance) {
				
				distance=d;
				
				
			}
			}
		
		System.out.println(d);
			
			
		}
		
		
		
	}



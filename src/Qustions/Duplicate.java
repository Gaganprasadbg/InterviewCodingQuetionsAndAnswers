package Qustions;

import java.util.ArrayList;
import java.util.List;

public class Duplicate {
	
	 public static void main(String[] args) {
	       int arr[] = {1,2,3,4,4,5,6,6,6,7};
	        int k = removeDuplicates(arr);
	        System.out.println("The array after removing duplicate elements is ");
	        for (int i = 0; i < k; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        System.out.println(removeDup(arr));
	    }
	    static int removeDuplicates(int[] arr) {
	        int i = 0;
	        for (int j = 1; j < arr.length; j++) {
	            if (arr[i] != arr[j]) {
	                i++;
	                arr[i] = arr[j];
	            }
	        }
	        return i + 1;
	    }
	    static List<Integer> removeDup(int arr[]){
	    	List<Integer> ls = new ArrayList<Integer>();
	    	boolean visited[] = new boolean[arr.length];
	    	
	    	for(int i=0;i<arr.length;i++) {
	    		int num=arr[i];
	    		if(visited[i]) {
	    			continue;
	    		}
	    		for(int j=0;j<arr.length;j++) {
	    			if(num == arr[j]) {
	    				visited[j]=true;
	    			}
	    		}
	    		
	    		ls.add(num);
	    	}
	    	return ls;
	    }
	}



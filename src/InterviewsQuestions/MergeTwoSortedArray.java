package InterviewsQuestions;

import java.util.Arrays;

public class MergeTwoSortedArray {

	public static void main(String[] args) {
		int[] arr2 = {1, 3, 5, 7};
        int[] arr1 = {2, 4, 6,6,6, 8};
        int i=0;
        int j=0;
        int k=0;
        int n1=arr1.length;
        int n2=arr2.length;
        int merged[]=new int[n1+n2];
        
        while(i<n1 && j<n2) {
        	if(arr1[i] <= arr2[j]) {
        		merged[k++]=arr1[i++];
        	}else {
        		merged[k++]=arr2[j++];
        	}
        }
        
        while(i<n1) {
        	merged[k++]=arr1[i++];
        }
        
        while(j<n2) {
        	merged[k++]=arr2[j++];
        }
        
        System.out.println(Arrays.toString(merged));
	}
}

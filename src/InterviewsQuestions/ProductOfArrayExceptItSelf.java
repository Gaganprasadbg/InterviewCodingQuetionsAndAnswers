package InterviewsQuestions;

import java.util.Arrays;

public class ProductOfArrayExceptItSelf {

//	Input: nums = [1,2,3,4]
//			Output: [24,12,8,6]
	public static void main(String[] args) {
		
		int arr[] = {1,2,3,4};
		int n=arr.length;
		int ans[]=new int[n];
		
		int prefix=1;//here will multiple element from left to right
		for(int i=0;i<n;i++) {
			ans[i]=prefix;
			prefix=prefix*arr[i];
		}
		System.out.println(Arrays.toString(ans));
		int sufix=1;//here opposite
		for(int i=n-1;i>=0;i--) {
			ans[i]=ans[i]*sufix;
			sufix=sufix*arr[i];
		}
		
		System.out.println(Arrays.toString(ans));
	}
}

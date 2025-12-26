package InterviewsQuestions;

import java.util.Arrays;

public class MoveNegativeNumberToRight {
public static void main(String[] args) {
	
	int[] arr = { -1, 3, -5, 7, -9, 2, -4, 8 };
	int n=arr.length;
	int left=0,right=n-1;
	
	while(left<right) {
		if(arr[left]>0) {
			left++;
		}else if(arr[right] < 0) {
			right--;
		}else {
			int temp=arr[left];
			arr[left]=arr[right];
			arr[right]=temp;
		}
	}
	System.out.println(Arrays.toString(arr));
}
}

package HeadOut;

import java.util.Arrays;

public class MoveOnesToEnd {

	public static void main(String[] args) {
		int arr[] = {1,0,1,0,1,1,1,0,0,1};
		
		int left=0;
		int right=arr.length-1;
		while(left<right) {
//			int mid =(right+left)/2;
			
			if(arr[left] == 0) {
				left++;
			}else if(arr[right] == 1) {
				right--;
			}else {
				int temp=arr[right];
				arr[right]=arr[left];
				arr[left]=temp;
				left++;
				right--;
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}

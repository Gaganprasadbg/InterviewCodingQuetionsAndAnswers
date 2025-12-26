package ATOZStrivers;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		int arr[] = {13,46,24,52,20,9};
		
		for(int i=1;i<arr.length;i++) {
			int currentEle=arr[i];//46
			int j=i-1;//1-0=0
			
			while(j>=0 && arr[j]>currentEle) {//
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=currentEle;
		}
		System.out.println(Arrays.toString(arr));
	}
}

package ATOZStrivers;

import java.util.Arrays;

public class SelectionSort {
public static void main(String[] args) {
	
	int arr[] = {13,46,24,52,20,9};
	
	for(int i=0;i<arr.length-1;i++) {
		int minIndex = i;
		for(int j=i;j<arr.length;j++) {
			if(arr[j]<arr[minIndex]) {//13<13//46<13//24<13//52<13//20<13//9<13
				int temp=arr[minIndex];
				arr[minIndex]=arr[j];
				arr[j]=temp;
			}
		}
	}
	
	System.out.println(Arrays.toString(arr));
}
}

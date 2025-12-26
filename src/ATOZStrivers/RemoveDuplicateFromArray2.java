package ATOZStrivers;

import java.util.Arrays;

public class RemoveDuplicateFromArray2 {

	public static void main(String[] args) {
		int arr[] = {1,2,3,3,4,4,5,5,6};
		int index=0;
		
		for(int i=1;i<arr.length-1;i++) {
			if(arr[index]!=arr[i]) {
				arr[index+1]=arr[i];
				index++;
			}
		}
		index++;
		
		System.out.println(Arrays.toString(arr));
	}
}

package ATOZStrivers;

import java.util.Arrays;

public class MoveZerosToEnd_2 {

	public static void main(String[] args) {
		
		int arr[] = {1,2,0,3,0,4,0,5,6};
		int index=-1;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				index=i;
				break;
			}
		}
		if(index>-1) {
			for(int j=index+1;j<arr.length;j++) {
				if(arr[j]!=0) {
					int temp=arr[j];
					arr[j]=arr[index];
					arr[index]=temp;
					index++;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}

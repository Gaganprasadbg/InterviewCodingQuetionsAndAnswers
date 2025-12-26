package ATOZStrivers;

import java.util.Arrays;

public class LeftRotateArrayByDposition {

	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4,5,6,7};
		int d=3;
		int temp[]=new int[d];
		
//		for(int i=0;i<d;i++) {
//			temp[i]=arr[i];
//		}
//		System.out.println(Arrays.toString(temp));
//		for(int j=d;j<arr.length;j++) {
//			arr[j-d]=arr[j];
//		}
//		int k=0;
//		for(int i=arr.length-d;i<arr.length;i++) {
//			arr[i]=temp[k];
//			k++;
//		}
		
//		for(int i=0;i<arr.length;i++){
//		    if(i<d){
//		        temp[i]=arr[i];
//		    }else{
//		        arr[i-d]=arr[i];
//		    }
//		}
//		int index=0;
//		for(int i=arr.length-d;i<arr.length;i++){
//		    arr[i]=temp[index];
//		    index++;
//		}
//		System.out.println(Arrays.toString(arr));

		for(int i=0;i<d;i++) {
			int first=arr[0];
			for(int j=0;j<arr.length-1;j++) {
				arr[j]=arr[j+1];
			}
			arr[arr.length-1]=first;
		}
		
		System.out.println(Arrays.toString(arr));
	}
}

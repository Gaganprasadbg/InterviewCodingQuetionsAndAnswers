package Qustions;

public class MaxAndMinArray {
public static void main(String[] args) {
	int arr[]= {1,4,6,9,0};
	int max=0;
	int min=arr[0];
	
	for(int i=0;i<arr.length;i++) {
		if(arr[i]>max) {
			max=arr[i];
		}
		if(arr[i]<min) {
			min=arr[i];
		}
	}
	
	System.out.println("Max --> "+max);
	System.out.println("Min-->"+ min);
}
}

package Qustions;

public class TwoArrayEqual {

	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4,5};
		int arr1[] = {3,2,4,1,5};
		boolean flag=true;
		int index=0;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[index]!=arr1[i]) {
				flag=false;
				break;
			}
			index++;
		}
		
		System.out.println(flag);
	}
}

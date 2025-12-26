package HeadOut;

public class RotatiionOfArray {

	public static void main(String[] args) {
		int arr[] = {11,12,7,8,9,10};
		
		int index = 0;
		int left = 0;
		int right = arr.length-1;
		
		while(left<right) {
			int mid = (right+left)/2;
			if(arr[mid] < arr[left] && arr[mid] < arr[right]) {
				index=mid;
				break;
			}else if(arr[mid] > arr[right]) {
				left = mid+1;
			}else {
				right=mid-1;
			}
		}
		
		System.out.println(index);
	}
}

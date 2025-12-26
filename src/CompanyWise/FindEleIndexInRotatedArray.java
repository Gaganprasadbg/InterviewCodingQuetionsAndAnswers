package CompanyWise;

public class FindEleIndexInRotatedArray {

	public static void main(String[] args) {
		int arr[] = {7,8,1,2,3,4,5,6};
		int tar = 2;
		int left=0;
		int right=arr.length-1;
		int index=-1;
		
		while(left<right) {
			int mid = (right+left)/2;
			
			if(arr[mid]== tar) {
				index=mid;
				break;
			}else if(arr[mid] <= tar) {
				left=mid+1;
			}else {
				right=mid-1;
			}
		}
		System.out.println(index);
	}
}

package ATOZStriversBinarySearch_01;

public class FindEleInRotatedArray {

	public static void main(String[] args) {
		int a[] = {7,8,9,10,1,2,3,4,5,6};
		int target = 1;
		int index=-1;
		int low=0;
		int high = a.length-1;
		
		while(low<=high) {
			
			int mid=(low+high)/2;
			if(a[mid]==target) {
				System.out.println(mid);
				break;
			}else if(a[low] <= a[mid]) {
				if(a[low] <= target && target <= a[mid]) {
					high = mid-1;
				}else {
					low=mid+1;
				}
			}else {
				if(a[mid] <= target && target <= a[high]) {
					low=mid+1;
				}else {
					high=mid-1;
				}
			}
		}
	}
}

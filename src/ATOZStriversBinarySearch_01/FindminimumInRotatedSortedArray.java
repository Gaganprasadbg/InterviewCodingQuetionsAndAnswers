package ATOZStriversBinarySearch_01;

public class FindminimumInRotatedSortedArray {

	public static void main(String[] args) {
		int a[] = {7,8,9,10,11,12,1,2,3,4,5,6};
		int target = 1;
		int ans=Integer.MAX_VALUE;
		int low=0;
		int high = a.length-1;
		
		while(low<=high) {
			int mid = (low+high)/2;
			if(a[mid]<=a[high]) {
				if(a[mid]<ans) {
					ans=a[mid];
				}
				high=mid-1;
			}else {
				if(a[mid]<ans) {
					ans=a[mid];
				}
				low=mid+1;
			}
		
		}
		
		System.out.println(ans);
	}
}

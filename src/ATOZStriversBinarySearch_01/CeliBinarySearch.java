package ATOZStriversBinarySearch_01;

public class CeliBinarySearch {

	public static void main(String[] args) {
		int[] a = {3, 4, 6, 7, 9, 12, 16, 17,18};
		int low = 0;
		int high = a.length-1;
		int ans=-1;
		int target=16;
		
		while(low<=high) {
			int mid = (low+high)/2;
			
			if(a[mid]>target) {
				ans=a[mid];
				high=mid-1;
			}else {
				low=mid+1;
			}
		}
		System.out.println(ans);
	}
}

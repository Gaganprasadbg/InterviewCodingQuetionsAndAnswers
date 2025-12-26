package ATOZStriversBinarySearch_01;

public class FindHowManyTimeArrayHaveBeenRotated {

	public static void main(String[] args) {
		//what is FindHowManyTimeArrayHaveBeenRotated?
		//-- if u find out index of minimum element of an array then that index will be the answer because arr has been in sorted and rotated right so
		int a[] = {7,8,9,10,11,1,2,3,4,5,6};
		int target = 1;
		int ans=Integer.MAX_VALUE;
		int index=-1;
		int low=0;
		int high = a.length-1;
		
		while(low<=high) {
			int mid = (low+high)/2;
			
			if(a[mid]<=a[high]) {
				if(a[mid]<ans) {
					ans=a[mid];
					index=mid;
				}
				high = mid-1;
			}else {
				if(a[mid]<ans) {
					ans=a[mid];
					index=mid;
				}
				low=mid+1;
			}
		}
		System.out.println(index);
	}
}

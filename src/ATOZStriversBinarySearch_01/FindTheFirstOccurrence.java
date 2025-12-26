package ATOZStriversBinarySearch_01;

public class FindTheFirstOccurrence {

	public static void main(String[] args) {
		
		int a[] = {3,4,13,13,13,20,40};
		int target = 13;
		int index=-1;
		int low=0;
		int high = a.length-1;
		
		while(low<=high) {
			int mid=(low+high)/2;
			
			if(a[mid] == target) {
				index=mid;
				high=mid-1;
			}else {
				low=mid+1;
			}
		}
		System.out.println(index);
	}
}

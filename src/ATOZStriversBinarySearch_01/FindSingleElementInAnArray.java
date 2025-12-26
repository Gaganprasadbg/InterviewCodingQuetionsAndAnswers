package ATOZStriversBinarySearch_01;

public class FindSingleElementInAnArray {

	public static void main(String[] args) {
		//let say
		int a[]= {1,1,2,2,3,3,4,4,5,6,6,7,7};
		//		(0,1)      (2,3)(4,5)(6,7)(8),  (9,10)  , (11,12)
			//  (even,odd),same,same,same odd,(odd,even)  (odd,even)
		//so if u see above pattern u can absorb pattern like 
			//if u stand at even position and next means right ele of u will be same or
			// if u stand at odd position and element to left should be same 
			//based on above condition we can say we are at left part of single ele so we can element left part 
		
		
		// but if u want to understand how?
		//lets describe right part
		//if u stands at odd and right element is same or
		//if u stands at even and left element is same 
		
		//here main difference is right and left element from which position u are standing at so read is once again u will get to konw
		int low=1;//because i am checking edge cases
		int high =a.length-1; // i dont want to come from last ele because i have condidtion to check right and left ele
		int ele=0;
		int n=a.length-1;
		//edge cases 
		if(n==1) {
			ele=a[0];
		}
		if(a[0] != a[1]) {
			ele=a[0];
		}
		if(a[n] != a[n-1]) {
			ele=a[n];
		}
		
		while(low <= high) {
			int mid=(low+high)/2;
			if((a[mid-1] != a[mid]) && (a[mid] != a[mid+1])) {
				ele=a[mid];
				break;
			}else if((mid%2==1 && a[mid-1] == a[mid]) || (mid%2==0 && a[mid] == a[mid+1])) {
				low=mid+1;
			}else {
				high=mid-1;
			}
			
		}
		
		System.out.println(ele);
	}
}

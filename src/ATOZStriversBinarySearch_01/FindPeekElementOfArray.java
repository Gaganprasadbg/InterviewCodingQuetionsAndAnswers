package ATOZStriversBinarySearch_01;

public class FindPeekElementOfArray {
	//peek element is nothing but if one ele is > left and > right ele 
	public static void main(String[] args) {
		
		int a[] = {1, 2, 3, 4, 5, 6, 7, 8, 5, 1};
		int n=a.length;
		int ele=0;
		int low = 1;
		int high = n-2;
		//edge cases
		if(n==1) {
			ele=a[0];
		}else if(a[0] > a[1]) {
			ele=a[0];
		}else if(a[n-1] > a[n-2]) {
			ele = a[n-1];
		}
		
		while(low<=high) {
			
			int mid = (low+high)/2;
			
			if(a[mid-1] < a[mid] && a[mid] > a[mid+1]) {
				ele=a[mid];
				break;
			}else if(a[mid]>a[mid-1]){
				low = mid+1;
			}else {
				high=mid-1;
			}
		}
		
		System.out.println(ele);
		
	}
}

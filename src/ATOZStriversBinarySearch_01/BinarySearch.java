package ATOZStriversBinarySearch_01;

public class BinarySearch {
	public static void main(String[] args) {
		int[] a = {3, 4, 6, 7, 9, 12, 16, 17};
        int target = 6;
        int n=a.length;
        int first=0;
        int last=n-1;
        int mid=0;
        
        while(first <= last) {
        	
        	mid=(first+last)/2;
        	
        	if(a[mid]==target) {
        		System.out.println("Elelment is at position"+mid);
        		break;
        	}else if(target >a[mid]) {
        		first=mid+1;
        	}else {
        		last=mid-1;
        	}
        }
//        System.out.println("Element not exist");
	}
}

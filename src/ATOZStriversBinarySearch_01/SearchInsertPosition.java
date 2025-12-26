package ATOZStriversBinarySearch_01;

public class SearchInsertPosition {

	public static void main(String[] args) {
		 int[] a = {3, 4, 7, 9, 12, 16, 17,18};
	     int target = 6;
	     int low = 0;
	     int high = a.length-1;
	     int index = a.length;
	     
	     while(low<=high) {
	    	 int mid = high+low/2;
	    	 
	    	 if(a[mid] >= target) {
	    		 index=mid;
	    		 high=mid-1;
	    	 }else {
	    		 low=mid+1;
	    	 }
	     }
	     System.out.println(index);
	}
}

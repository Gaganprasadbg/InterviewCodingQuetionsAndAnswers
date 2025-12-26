package ATOZStriversBinarySearch_01;

public class FloorBinarySearch {

	public static void main(String[] args) {
		int[] a = {3, 4, 6, 7, 9, 12, 16, 17,18};
	     int target = 18;
	     int low = 0;
	     int ans=-1;
	     int high=a.length-1;
	     
	     while(low<=high) {
	    	 int mid=(high+low)/2;
	    	 
	    	 if(a[mid] < target) {
	    		 ans=a[mid];
	    		 low=mid+1;
	    	 }else {
	    		 high=mid-1;
	    	 }
	     }
	     System.out.println(ans);
	}
}

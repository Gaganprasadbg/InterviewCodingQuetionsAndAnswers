package ATOZStrivers;

public class CheckArrayIsSorted {

	public static void main(String[] args) {
		
		int arr[] = {1,2,3,4,5};
		boolean isArrSorted=false;
		
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]<=arr[i+1]) {
				isArrSorted=true;
			}else {
				isArrSorted=false;
			}
		}
		System.out.println(isArrSorted);
	}
}

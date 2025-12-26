package ATOZStrivers;

public class TwoSumProblem {

	public static void main(String[] args) {
		 int arr[] = {1,2,3,5,6};
		 int target = 5;
		 int firstIndex=0;
		 int secondIndex=0;
		 for(int i=0;i<arr.length-1;i++) {
			 if(arr[i]+arr[i+1] == target) {
				 firstIndex=i;
				 secondIndex=i+1;
			 }
		 }
		 
		 System.out.println(firstIndex+", "+secondIndex);
	}
}

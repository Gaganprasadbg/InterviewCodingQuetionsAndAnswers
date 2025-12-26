package ATOZStrivers;

public class LinearSearch_1 {

	public static void main(String[] args) {
		 int arr[]= {1,2,3,4,5,6,8};
		 int target=7;
		 for(int i=0;i<arr.length;i++) {
			 if(arr[i]==target) {
				 System.out.println(i);
				 break;
			 }
		 }
			 System.out.println("-1");
	}
}

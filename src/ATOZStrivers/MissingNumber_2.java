package ATOZStrivers;

public class MissingNumber_2 {

	public static void main(String[] args) {
		int arr[] = {1,2,4,5};
		int n=5;
		int s1=(n*(n+1))/2;
		int s2=0;
		System.out.println(s1);
		for(int i=0;i<arr.length;i++) {
			s2=s2+arr[i];
		}
		System.out.println(s2);
	}
}

package ATOZStrivers;

public class MissingNumber_1 {

	public static void main(String[] args) {
		int arr[] = {1,2,4,5};
		int n=5;
		int s1=0;
		int s2=0;
		while(n>=0) {
			s1=s1+n;
			n--;
		}
		System.out.println(s1);
		for(int i=0;i<arr.length;i++) {
			s2=s2+arr[i];
		}
		System.out.println(s2);
		System.out.println("Missing Number Is :-"+(s1-s2));
	}
}

package ATOZStrivers;

public class MaximumConsecutiveOnes {

	public static void main(String[] args) {
		int arr[] = {1,0,1,1,0,0,1,1,1,0,1,1,1,1,1,1};
		int max=0;
		int count=0;
		int start=0;
		int end=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i] ==1) {
				count++;
				if(count>max) {
					max=count;
					end=i;
				}
			}else { 
				count=0;
			}
		}
		System.out.println(max);
		System.out.println("Start index :- "+(end-max)+" ,End index :- "+end);
	}
}

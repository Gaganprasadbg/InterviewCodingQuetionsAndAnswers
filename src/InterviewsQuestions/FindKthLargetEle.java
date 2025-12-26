package InterviewsQuestions;

import java.util.PriorityQueue;
import java.util.Queue;

public class FindKthLargetEle {

	public static void main(String[] args) {
		
		int arr[] = {1,2,4,8,5,9};
		int k=3;
		Queue<Integer> q= new PriorityQueue<Integer>((a,b)->b-a);
		for(int a:arr) {
			q.add(a);
		}
		System.out.println("Queue Ele is"+q);
		
		for(int i=0;i<k-1;i++) {
			q.poll();
		}
		
		System.out.println("K this Largest Ele Is :-"+q.peek());
		
	}
}

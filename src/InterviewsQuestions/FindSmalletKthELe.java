package InterviewsQuestions;

import java.util.PriorityQueue;
import java.util.Queue;

public class FindSmalletKthELe {

	public static void main(String[] args) {
		
		int arr[] = {1,2,4,8,5,9};
		int k=3;
		Queue<Integer> q= new PriorityQueue();
		
		for(int a:arr) {
			q.add(a);
		}
		System.out.println("All Queue Elements :- "+q);
		for(int i=0;i<k-1;i++) {
			q.poll();
		}
		System.out.println(k+"th smallet ELe :- "+q.peek());
	}
}

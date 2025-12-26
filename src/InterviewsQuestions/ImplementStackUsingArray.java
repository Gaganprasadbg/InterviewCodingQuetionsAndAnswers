package InterviewsQuestions;

class Stack{
	
	private int arr[];
	private int capacity;
	private int topEle;
	
	Stack(int size){
		arr=new int[size];
		capacity=size;
		topEle=-1;
	}
	
	public boolean isEmpty() {
		return topEle == -1;
	}
	
	public boolean isFull() {
		return capacity == topEle-1;
	}
	
	public void push(int x) {
		if(isFull()) {
			resize();
		}
		arr[++topEle]=x;//preIncrement :- first it will increment topEle with 1 and then add ele to that index
	}
	
	public int pop() {
		if(isEmpty()) {
			System.out.println("Stack is Empty");
			return -1;
		}
		return arr[topEle--];//post-decrement :- first it will return element of intial index then reduce/substract 1 from topEle in post decrement case
	}
	
	public int peek() {
		if(isEmpty()) {
			System.out.println("Stack Is Empty");
			return -1;
		}
		return arr[topEle];
	}
	
	public int size() {
		return topEle;
	}
	
	private void resize() {
        int newCapacity = capacity + capacity / 2;  // 1.5x
        int[] newArr = new int[newCapacity];

        // Copy elements
        for (int i = 0; i <= topEle; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;
        capacity = newCapacity;

        System.out.println("Resized to " + newCapacity);
    }
}


public class ImplementStackUsingArray {

	public static void main(String[] args) {
		Stack s=new Stack(2);
		
		s.push(10);
		s.push(20);
		System.out.println(s.peek());
		System.out.println(s.size());
	}
}

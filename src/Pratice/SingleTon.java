package Pratice;

public class SingleTon {

	private static SingleTon instance;
	
	private SingleTon() {
		System.out.println("Instance Created");
	}
	
	public static SingleTon getInstance() {
		if(instance==null) {
			instance = new SingleTon();
		}
		return instance;
	}
}

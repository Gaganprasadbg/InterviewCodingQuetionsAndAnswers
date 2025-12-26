package Pratice;
import Pratice.SingleTon;
public class SingleTonConceptImplementation {

	public static void main(String[] args) {
		 
		SingleTon s1 = SingleTon.getInstance();
		SingleTon s2 = SingleTon.getInstance();
		
		if(s1 == s2) {
			System.out.println("Both Are Same");
		}else {
			System.out.println("Both Are Not Same Oblject");
		}
	}
}

package Akami;

import java.util.HashMap;
import java.util.Map;

public class PrimeNumber {

	public static void main(String[] args) {
//		int num = 9;
//		boolean isPrime=true;
//		
//		if(num < 2) {
//			isPrime=false;
//		} else if(num == 2) {
//			isPrime=true;
//		}
//		
//		for(int i=2; i<num;i++) {//divisible by itself or 1
//			if(num % i == 0) {
//				isPrime = false;
//				break;
//			}
//		}
//		//--2 5%2 == 0 isPrime = false
//		//--3 5%3 == 0 isPrime = false
//		//--4 5%4 == 0 isPrime = false
//		
//		
//		System.out.println(isPrime ? "its a prime number" : " not a prime number");
		
		
//		String vowels="aeiouAEIOU";
//		int count =0;
//		
//		for(int i=0;i<str.length();i++) {
//			
//			if(vowels.indexOf(str.charAt(i)) != -1) {
//				count++;
//			}
//		}
//		
//		System.out.println(count);
		
//		Map<Character, Integer> mp = new HashMap<Character,Integer>();
//		
//		for(int i=0;i<str.length();i++) {
//			char ch = str.charAt(i);
//			if(ch != ' ') {
//				mp.put(ch, mp.getOrDefault(ch, 0)+1);
//			}
//		}
		
//		System.out.println(mp);
		
		String str = "Hello World";
		boolean visited[] = new boolean[str.length()];
		
		for(int i=0;i<str.length();i++) {
			char ch =str.charAt(i);
			int count = 0;
			if(visited[i]) {
				continue;
			}
			for(int j=0;j<str.length();j++) {
				if(ch == str.charAt(j)) {
					count++;
					visited[j]=true;
				}
			}
			if(ch != ' ') {
				System.out.println(ch +" -- > "+ count);
			}
		}
		
	}
}

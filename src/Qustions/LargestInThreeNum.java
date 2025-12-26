package Qustions;

public class LargestInThreeNum {
public static void main(String[] args) {
	int num1=2;
	int num2=8;
	int num3=4;
	int largest=0;
	
	if((num1>num2 && num1>num3)) {
		largest=num1;
	}else if(num2>num1 && num2>num3) {
		largest=num2;
	}else {
		largest=num3;
	}
	
	System.out.println(largest);
}
}

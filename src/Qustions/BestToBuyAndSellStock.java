package Qustions;

public class BestToBuyAndSellStock {

	public static void main(String[] args) {
		int left=0;//left pointer 
		int right=1;//right pointer
		int maxProfit=0;//maximum profit 
		
		int arr[]= {1,3,5,7,9,16};// array of values
		while(right<arr.length) { //iterating array
			if(arr[left]<arr[right]) { // applying condition if left index element in array is less than right index element array then move inside
				int profit=arr[right]-arr[left]; //subtracting values from right index to left index because anyway here we have if condition like left<right so 
				//if condition is true means then right should be greater than left so we didn't get any negative value here.
				if(profit>maxProfit) {// if comparing profit is greater than maxProfit if it is true then we are updating profit value to maxProfit.
					maxProfit=profit;
				}
			}else {// inside else left=right means and why we are doing this because if condition we have left ele is less than right index ele but if condition not satsfied means it comes to else condition
				// at that time we are changing left index as right index eg:- for first time left=0,right=1, next when it comes to else block here we are changing left value to left=1,next time left=3, same 
				//increment by is contiune because after if and else block we are incrementing right value by one.
				left=right;
			}
			right++;
		}
		
		System.out.println(maxProfit);// after all ittreation we get largest distance of array 
		// finally the pgm represent largest distance in array, if you have idea on largest and least space in array then you can easly understand.
	}
}

package ATOZStriverString;

import java.util.HashMap;
import java.util.Map;

public class RomanNumbertoIntegerandviceversa {

	/*
	 * Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.

Symbol       Value
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
For example, 2 is written as II in Roman numeral, just two ones added together. 12 is written as XII, which is simply X + II. The number 27 is 
written as XXVII, which is XX + V + II.

				Input: s = "LVIII"
				Output: 58
				Explanation: L = 50, V= 5, III = 3.
	 */
	public static void main(String[] args) {
		
		System.out.println(romanToInt("IV"));
		System.out.println("Integer TO Roman:-"+intToRoman(4));
	}
	
	public static int romanToInt(String str) {
		Map<Character,Integer> map=new HashMap<Character,Integer>();
		map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        int romanInt=0;
        for(int i=0;i<str.length();i++) {
        	int value = map.get(str.charAt(i));
        	if(i+1 < str.length() && value < map.get(str.charAt(i+1))) {
        		romanInt=romanInt-value;
        	}else {
        		romanInt=romanInt+value;
        	}
        }
        return romanInt;
	}
	
	public static StringBuilder intToRoman(int num) {
		int[] values   = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
		String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
		StringBuilder outPut=new StringBuilder();
		for(int i=0;i<values.length;i++) {
			while(num>=values[i]) {
				num=num-values[i];
				outPut.append(symbols[i]);
			}
		}
		return outPut;
	}
}

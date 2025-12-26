package ImportantQuestions;

import java.util.ArrayList;
import java.util.List;

public class ExtractIntegerFormString {

	public static void main(String[] args) {
		 String str = "a12b3c45";
		 //out put = 12,3,45
		 
		 List<Integer> ls = new ArrayList<Integer>();
		 StringBuilder sb=new StringBuilder();
		 
		 for(char ch:str.toCharArray()) {
			 if(Character.isDigit(ch)) {
				 sb.append(ch);
			 }else {
				 if(sb.length()>0) {
					 ls.add(Integer.parseInt(sb.toString()));
					 sb.setLength(0);
				 }
			 }
		 }
		 
		 if(sb.length()>0) {
			 ls.add(Integer.parseInt(sb.toString()));
			 
		 }
		 
		 System.out.println(ls);
				 }
}

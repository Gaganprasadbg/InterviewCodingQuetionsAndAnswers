package InterviewsQuestions;

import java.util.ArrayList;
import java.util.List;

public class CompressCharArray {

	//input = {'a','a','a','b','c','c','d','g','g'};
	//outPut = {'a','3','c','2','g','2'};
	//we need to ignore if character is present only one time
	
	public static void main(String[] args) {
		char input[] = {'a','a','a','b','c','c','d','g','g'};
		List ls=new ArrayList();
		int count=1;
		for(int i=1;i<input.length;i++){
			
			if(input[i] == input[i-1]) {
				count++;
			}else {
				if(count>1) {
					ls.add(input[i-1]);
					ls.add(count);
				}
					
				count=1;
			}
		}
		if(count>1) {
			ls.add(input[input.length-1]);
			ls.add(count);
		}
		System.out.println(ls);
	}
}

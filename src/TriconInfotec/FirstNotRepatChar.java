package TriconInfotec;

public class FirstNotRepatChar {

	public static void main(String[] args) {
		String input = "aabbccddeefg";
        String output = "_";
        
        for(int i=0;i<input.length();i++) {
        	char ch=input.charAt(i);
        	boolean unique=true;
        	
        	for(int j=0;j<input.length();j++) {
        		if(i!=j && ch == input.charAt(j)) {
        			unique=false;
        			break;
        		}
        	}
        	
        	if(unique) {
        		output=String.valueOf(ch);
        		break;
        	}
        }
        System.out.println(output);
	}
}

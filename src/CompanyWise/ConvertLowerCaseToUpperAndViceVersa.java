package CompanyWise;

public class ConvertLowerCaseToUpperAndViceVersa {

	public static void main(String[] args) {
		//convert lower case char to upper case and vice versa
        String str="My Name is Arun";
        String result="";
        
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(Character.isLetter(ch)){
                if(Character.isLowerCase(ch)){
                result+=Character.toUpperCase(ch);
                }else if(Character.isUpperCase(ch)){
                result+=Character.toLowerCase(ch);
             }
            }else{
                result+=ch;
            }
            
        }
        
        System.out.println(result);
	}
}

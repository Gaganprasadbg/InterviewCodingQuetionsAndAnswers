package CompanyWise;

public class CountUniqueCharacterInString {

	public static void main(String[] args) {
		String str="I am a good boy";
        int count =0;
        for(int i=0;i<str.length();i++){
            boolean unique=true;
            char ch = str.charAt(i);
            for(int j=0;j<str.length();j++){
                if(i!=j && ch == str.charAt(j)){
                    unique=false;
                    break;
                }
            }
            if(unique){
                count++;
            }
            
        }
        System.out.println("Unique Character Count in string :- "+count);
	}
}

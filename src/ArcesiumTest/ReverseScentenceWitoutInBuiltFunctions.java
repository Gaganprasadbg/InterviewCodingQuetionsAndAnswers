package ArcesiumTest;

public class ReverseScentenceWitoutInBuiltFunctions {

	public static void main(String[] args) {
		//reverse secentence without using split function
	       String str ="Online Java Compiler";
	       String rev="";
	       int left=0;
	       int right=str.length();
	       for(int i=str.length()-1;i>=0;i--){
	           char ch = str.charAt(i);
	           if(ch == ' '){
	               left=i;
	            //   String st=str.substring(left,right);
	            //   String revSt="";
	            //   for(int j=st.length()-1;j>=0;j--){
	            //       revSt=revSt+st.charAt(j);
	            //   }
	               rev=rev+str.substring(left,right);
	               right=i;
	           }
	       }
	       rev=rev+str.substring(0,right);
	       System.out.println(rev);
	}
}

package CompanyWise;

public class SAIGroup {

	//find occurance without using map/any inbuilt methods
	
	public static void main(String[] args) {
		String str="aabbccdeeffghh";
		String occ="";
		boolean visited[] = new boolean[str.length()];
		
		for(int i=0;i<str.length();i++) {
			if(visited[i]) {
				continue;
			}
			char ch=str.charAt(i);
			int count=0;
			for(int j=0;j<str.length();j++) {
				if(str.charAt(j)==ch) {
					count++;
					visited[j]=true;
				}
			}
			System.out.println(ch +" = "+count);
		}
	}
}

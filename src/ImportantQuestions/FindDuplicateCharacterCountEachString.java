package ImportantQuestions;

public class FindDuplicateCharacterCountEachString {

	public static void main(String[] args) {
		String[] words = {"ShivanshiSharma", "ManviBhardwaj", "SonaliGupta", "PoojaPathak"};
		for(String str : words) {
			System.out.println(str+" --> "+findDuplicateCharCount(str));
		}
	}
	
	static int findDuplicateCharCount(String str) {
		String unique="";
		String duplicate="";
		
		for(int i=0;i<str.length();i++) {
			char ch = Character.toLowerCase(str.charAt(i));
			if(!unique.contains(String.valueOf(ch))) {
				unique = unique+ch;
			}else {
				if(!duplicate.contains(String.valueOf(ch))) {
					duplicate = duplicate+ch;
				}
			}
		}
		System.out.println("Duplicate Character :- "+duplicate);
		return duplicate.length();
	}
}

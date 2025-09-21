package org.String;

public class CountAlphabet_Digit_SC {
	
	public static void main(String[] args) {
		
		//using with inbuilt function
		String a = "abcd12^&";
		
		int ac = 0, dc=0, sc=0;
		
		for(int i = 0; i<=a.length()-1; i++) {
			char ch = a.charAt(i);
			if(Character.isAlphabetic(ch))
				ac++;
			else if(Character.isDigit(ch))
				dc++;
			else
				sc++;
		}
		System.out.println("Alphabet character count : "+ac);
		System.out.println("digit character count : "+dc);
		System.out.println("Special character count : "+sc);
	}
	
//  using without inbuilt function
	
//	public static void main(String[] args) {
//		
//		String a = "abc123%^&";
//		
//		int ac = 0, dc=0, sc=0;
//		
//		for(int i = 0; i<=a.length()-1; i++) {
//			char ch = a.charAt(i);
//			if(ch >= 'A'&& ch<='Z' || ch >= 'a' && ch <= 'z')
//				ac++;
//			else if(ch >= '0' && ch<='9')
//				dc++;
//			else
//				sc++;
//		}
//		System.out.println("Alphabet character count : "+ac);
//		System.out.println("digit character count : "+dc);
//		System.out.println("Special character count : "+sc);
//	}
	
}

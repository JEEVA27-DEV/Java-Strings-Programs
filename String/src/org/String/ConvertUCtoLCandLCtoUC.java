package org.String;

public class ConvertUCtoLCandLCtoUC {
	
	public static void main(String[] args) {
		
		// using inbuilt function
		String s = "abcDEF";
		
		char ch[] = s.toCharArray();
		for(int i = 0; i<=ch.length-1; i++) {
			if(Character.isUpperCase(ch[i])) {
				ch[i] = (char) Character.toLowerCase(ch[i]);
			}
			else if(Character.isLowerCase(ch[i]))
				ch[i] = (char) Character.toUpperCase(ch[i]);
		}
		System.out.println(ch);
	}

//	public static void main(String[] args) {
//		
//		String s = "abcDEF4";
//		
//		char ch[] = s.toCharArray();
//		for(int i = 0; i<=ch.length-1; i++) {
//			if(ch[i] >= 'A'&&ch[i]<='Z') {
//				ch[i] = (char) (ch[i]+32);
//			}
//			else if(ch[i] >= 'a'&&ch[i]<='z')
//				ch[i] = (char) (ch[i]-32);
//		}
//		System.out.println(ch);
//	}

}

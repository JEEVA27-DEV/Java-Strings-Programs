package org.String;

public class ConvertFirstUpperCase {

	public static void main(String[] args) {
	// 1st approach using without inbuilt function
		
		String s = "jeeva iS goOd bOY";
		char ch[] = s.toCharArray();

		for(int i =0; i<ch.length; i++) {
			if(i==0 && ch[i]!=' '||ch[i]!=' '&&ch[i-1]==' ') {
				if(Character.isLowerCase(ch[i]))
					ch[i] = Character.toUpperCase(ch[i]);
			}
			else if(Character.isUpperCase(ch[i]))
				ch[i] = Character.toLowerCase(ch[i]);
			System.out.print(ch[i]);
		}
		
	
	//	2nd approach using inbuilt fuction
//		String s = "jeeva iS goOd bOY";
//		s= s.toLowerCase();
//		char ch [] = s.toCharArray();
//		
//		for(int i =0; i<ch.length; i++) {
//			if(i==0 && ch[i] != ' '||ch[i]!=' '&& ch[i-1]==' ')
//				ch[i] = Character.toUpperCase(ch[i]);
//			System.out.print(ch[i]);
//		}
	}
}
// 3rd approach
//String s = "jeeva iS goOd bOY";
//
//char ch[] = s.toCharArray();
//
//for(int i =0; i<ch.length; i++) {
//	if(i==0 && ch[i]!=' '||ch[i]!=' '&&ch[i-1]==' ') {
//		if(ch[i]>='a'&&ch[i]<='z') {
//			ch[i] = (char) (ch[i] -32);
//			}
//	}
//  else if(ch[i] >='A'&&ch[i]<='Z') {
//  ch[i] = (char)(ch[i] +32);
//  }	
//	System.out.print(ch[i]);
//}

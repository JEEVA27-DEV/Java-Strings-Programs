package org.String;

public class CountVowelAndConsonent {

	public static void main(String[] args) {

		String a = "abcde&*";
		a=a.toLowerCase();
		int v =0 , c=0;
		for(int i = 0; i<=a.length()-1; i++) {
			char ch = a.charAt(i);
			//ch = Character.toLowerCase(ch);
			if(Character.isAlphabetic(ch))
				if(ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'||ch == 'u')
					v++;
				else
					c++;
		}
		System.out.println("vowels count is "+v);
		System.out.println("consonent count is "+c);
	}

}

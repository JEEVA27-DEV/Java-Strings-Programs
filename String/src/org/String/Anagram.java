package org.String;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		
		String a = "listen";
		String b = "silent";

		System.out.println(isAnagram(a,b)?"It is a Anagram": "It is not a Anagram");
	
	}
	public static boolean isAnagram(String a,String b) {
		
		if(a.length() != b.length())
			return false;
		
		a=a.toLowerCase();
		b=b.toLowerCase();
		
		char ch1[] = a.toCharArray();
		Arrays.sort(ch1);
		char ch2[] = b.toCharArray();
		Arrays.sort(ch2);
		return Arrays.equals(ch1, ch2);
	}
}

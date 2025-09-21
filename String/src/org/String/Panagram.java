package org.String;

import java.util.HashSet;

public class Panagram {

	public static void main(String[] args) {

		String s = "abcdefghijklmnopqrstuvwxyz";
		
		System.out.println(ispanagram(s)?"it is a panagram ":"it is not a"
				+ "panagram");
		
	}
	public static boolean ispanagram(String s) {

		HashSet<Character> hs = new HashSet<Character>();
		for(int i = 0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(Character.isAlphabetic(ch)) {
				hs.add(ch);
			}
		}
		return hs.size() == 26;
 		
	}

}

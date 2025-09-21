package org.String;

import java.util.HashMap;

public class OccurenceUsingCollection {

	public static void main(String[] args) {
		
		String s = "jeeva";
		
		HashMap <Character,Integer> hs = new HashMap <Character,Integer>();
		
		for(int i=0; i<s.length(); i++) {
			hs.put(s.charAt(i), hs.getOrDefault(s.charAt(i), 0)+1);
		}
		System.out.println(hs);
	}
}

package org.String;

public class PanagramWithoutInbuiltFunction {

	public static void main(String[] args) {

		String s = "aabcdefghijklmnopqrstuvwxyz";

		System.out.println(ispanagram(s) ? "it is a panagram " : "it is not a" + "panagram");

	}

	public static boolean ispanagram(String s) {
		
		s=s.toLowerCase();
		boolean b[] = new boolean[26];
		
		for(int i = 0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(ch>='a'&&ch<='z')
				b[ch-97] = true;
		}
		for(int i = 0; i<b.length; i++) {
			if(b[i] == false)
				return false;
		}
		return true;
	}
	
}

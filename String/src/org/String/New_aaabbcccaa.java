package org.String;

public class New_aaabbcccaa {

	public static void main(String[] args) {
		
		String s = "aaabbcccaa";
		char ch[] = s.toCharArray();
		int count = 1;
		for(int i =0; i<s.length()-1;i++) {
			if(ch[i] == ch[i+1]) {
				count++;
			}
			else {
				System.out.println(ch[i]+" "+count);
				count = 1;
			}
		}
		System.out.println(ch[ch.length-1]+" "+count);
	}
}

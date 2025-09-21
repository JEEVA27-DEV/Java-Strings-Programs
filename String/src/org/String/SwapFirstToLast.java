package org.String;

import java.util.Arrays;

public class SwapFirstToLast {

	public static void main(String[] args) {
		
		String s = "jeeva is good boy";

		String c ="";
		String a[] = s.split(" ");
		for(int i = 0; i<a.length; i++) {
			char b[] = Swap(a[i]);
			c=c+new String(b)+" ";
		}
		System.out.println(c);
	}
	public static char[] Swap(String s) {
	
		char ch[] = s.toCharArray(); //String a ="";
		
		if(ch.length>1) {
			char temp = ch[0];
			ch[0] = ch[ch.length-1];
			ch[ch.length-1] = temp;
		}
		
		return ch;
		
	}
}

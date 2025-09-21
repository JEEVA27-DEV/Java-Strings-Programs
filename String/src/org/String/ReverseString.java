package org.String;

import java.util.Arrays;

public class ReverseString {
	public static void main(String[] args) {
		
		// approach 3 using inbuilt function
		String a = "abcde";
		StringBuffer sb = new StringBuffer(a);
		StringBuffer rev = sb.reverse();
		String s = rev.toString();
		System.out.println(s);
		//     or
//		String c = new StringBuffer(a).reverse().toString();
//		System.out.println(c);
		
	}
	
	
	
	// approach 2 recommended
//	public static void main(String[] args) {	
//		String a = "abcde";
//		char[] ch = a.toCharArray();
//		int i =0, j = ch.length-1;
//		while(i<j) {
//			char temp = ch[i];
//			ch[i] = ch[j];
//			ch[j] = temp;
//			i++;j--;
//		}
//		System.out.println(ch);
//		System.out.println();
//	}
	
// approach 1 not recommended
//	public static void main(String[] args) {
//		String a = "abc";	
//		String rev =  "";
//		for(int i =a.length()-1; i>= 0 ;i--) {
//			char ch = a.charAt(i);
//			rev = rev+ch;
//		}
//		System.out.println(rev);
//	}

}

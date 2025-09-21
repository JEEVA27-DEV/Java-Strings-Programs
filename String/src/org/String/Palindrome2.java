package org.String;

public class Palindrome2 {

	public static void main(String[] args) {
		
		String s = "gadag";
		if(isPalindrome(s))
			System.out.println("It is a Palindrome");
		else
			System.out.println("it is not a Palindrome");
		
	}
	public static boolean isPalindrome(String s) {
		
		// using inbuilt function
		return s.equals(new StringBuffer(s).reverse().toString()) ;
		
		
//		char ch[] = s.toCharArray();
//		int i = 0, j =ch.length-1;
//		while(i<j) {
//			if(ch[i] != ch[j])
//				return false;
//			i++; j--;
//		}
//		return true;
	}
}

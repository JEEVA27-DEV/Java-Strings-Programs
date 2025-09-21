package org.String;

public class Palindrome1 {

	public static void main(String[] args) {

		String s = "gadage";
		if(isPalindrome(s))
			System.out.println("It is a Palindrome");
		else
			System.out.println("it is not a Palindrome");
		
	}
	public static boolean isPalindrome(String s) {
		
		String rev = "";
		for(int i =s.length()-1;i>=0; i--) {
			char ch = s.charAt(i);
			rev = rev + ch;
		}
		return s.equals(rev);
	}

}

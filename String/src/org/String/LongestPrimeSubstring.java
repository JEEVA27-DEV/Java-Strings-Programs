package org.String;

public class LongestPrimeSubstring {

	public static void main(String[] args) {
		
		String s = "abacaba";
		int maxlength = 0; String longest = "";
		for(int i =0; i<=s.length()-1; i++) {
			for(int j =i; j<=s.length(); j++) {
				String sub = s.substring(i, j);
				if(ispalindrome(sub))
					if(maxlength < sub.length()) {
						maxlength = sub.length();
						longest = sub;
					}
				
			}
		}
		System.out.println(longest);
	}
	public static boolean ispalindrome(String s) {
		
		String rev= new StringBuffer(s).reverse().toString();
		return s.equals(rev);
	}
}

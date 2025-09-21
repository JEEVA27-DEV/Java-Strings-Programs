package org.String;
import java.util.HashSet;

public class CheckUnique {

	public static void main(String[] args) {
		
		String s = "jeeva";
		System.out.println((isUniq(s)?"Uniq":"Not uniq"));
	}
	public static boolean isUniq(String s) {
		
		HashSet<Character> hs = new HashSet<Character>();
		for(int i =0; i<s.length(); i++) {
			hs.add(s.charAt(i));
		}
		return hs.size() ==  s.length();  
		
//		for(int i =0; i<s.length(); i++) {
//			for(int j =i+1; j<s.length(); j++) {
//				if(s.charAt(i)== s.charAt(j))
//					return false;
//			}
//		}
//		return true;
	}
}

package org.String;

public class RemoveExtraSpaces {

	public static void main(String[] args) {
		
		String s = "    jeeva      is   good      boy";
		
		String a = s.trim().replaceAll("\s+"," ");
		
		System.out.println(a);
	}
}

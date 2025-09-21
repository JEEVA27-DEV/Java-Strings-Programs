package org.String;

public class New_ab12cd34ef3 {
	public static void main(String[] args) {
		
		String s = "ab12cd34ef3";
		String a="";
		char ch[] = s.toCharArray();
		
		for(int i = 0; i<s.length(); i++) {
			switch(ch[i]) {
			case '0' : a+="zero";
			break;
			case '1' : a+="one";
			break;
			case '2' : a+="two";
			break;
			case '3' : a+="three";
			break;
			case '4' : a+="four";
			break;
			case '5' : a+="five";
			break;
			case '6' : a+="six";
			break;
			case '7' : a+="seven";
			break;
			case '8' : a+="eight";
			break;
			case '9' : a+="nine";
			break;
			default: a += ch[i];
			}
			
		}
		System.out.print(a);
	}
}

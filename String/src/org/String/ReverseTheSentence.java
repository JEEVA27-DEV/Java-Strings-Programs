package org.String;

public class ReverseTheSentence {

	public static void main(String[] args) {
		
//		String s = "jeeva is good boy";
//		String  a[] = s.split(" ");
//		for(int i = a.length-1;i>=0; i--) {
//			System.out.print(a[i]+" ");
//		}
		
		String s = "jeeva is good boy";
	
		String word="", main="";
		char ch[] = s.toCharArray();
		for(int i = 0;i<ch.length;i++) {
			if(ch[i] != ' ') {
				word = word+ch[i];
			}
			else {
				main =" "+ word+main;
				word="";
			}	
		}
		main = word + main;
		System.out.println(main);
	}
}

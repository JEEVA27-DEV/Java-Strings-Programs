package org.String;

public class ReverseEachWord {
	public static void main(String[] args) {
		
		//Inbuilt fuction
		String s = "jeeva is good boy";
		String a[] = s.split(" ");
		String rev="";
		for(int i =0; i<a.length; i++) {
			rev =rev + reverse(a[i])+" ";	
		}	
		System.out.println(rev);
	}
	public static String reverse(String a) {
		
		return new StringBuffer(a).reverse().toString();
	}
		
//		String s = "jeeva is good boy";
//		String word ="", main = "";
//		char ch [] = s.toCharArray();
//		for(int i = 0; i<ch.length; i++) {
//			if(ch[i] != ' ') {
//				word = ch[i] + word;
//			}
//			else {
//				main = main +word+" "; 
//				word = "";
//			}
//		}
//		main = main + word;
//		System.out.println(main);
//	}
}

package org.String;

public class New_a3b2c3c2 {

	public static void main(String[] args) {
		
		String s = "a3b2c3d2k2";
		
		String main="";
		char ch[] = s.toCharArray();
		for(int i =0 ; i<ch.length; i++) {
			if(ch[i]>= '0' && ch[i] <= '9') {
				String x = convert(ch[i],ch[i-1]);
				main = main + x;
			}
		}
		System.out.println(main);
	}
	public static String convert(char a,char b) {
		
		String x = "";
		for(int i = 0; i<a-48; i++) {
			x = x + b;
		}
		return x;
	} 
}

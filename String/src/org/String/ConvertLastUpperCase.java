package org.String;

public class ConvertLastUpperCase {

	public static void main(String[] args) {

		String s= "jeeva iS goOd bOy";
		
		char ch[] = s.toCharArray();
		
		for(int i =0; i<=ch.length-1; i++) {
			if(i==ch.length-1 && ch[i] != ' ' || ch[i] != ' ' && ch[i+1] == ' ') {
				if(ch[i]>='a'&&ch[i]<='z') 
				ch[i] = (char) (ch[i] -32);
			}
			else if (ch[i] >= 'A' && ch[i] <= 'Z')
				ch[i] = (char) (ch[i] + 32);
			System.out.print(ch[i]);
		}
		
	}

}

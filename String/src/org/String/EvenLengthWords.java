package org.String;

public class EvenLengthWords {

	public static void main(String[] args) {
		
		String s= "jeeva is good boy";
		
		String a []=s.split(" ");
		for(int i = 0; i<a.length; i++) {
			if(a[i].length()%2==0)
				System.out.println(a[i]);
		}
	}
}

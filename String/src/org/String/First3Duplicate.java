package org.String;

public class First3Duplicate {

	public static void main(String[] args) {
		
		String s = "jjeabvevaccsshrfouh"; int dup = 0;
		
		char ch[] = s.toCharArray();
		boolean b[]= new boolean[ch.length];
		for(int i =0; i<ch.length; i++) {
			if(b[i] == false) {
				int count = 1; 
				for(int j = i+1; j<ch.length; j++) {
					if(ch[i]  == ch[j]) {
						count++;
					    b[j]= true;
					}
				}
				if(count>1)
					dup++;
					System.out.println(ch[i]);
					if(dup == 3)
						break;
			}
		
		}
	}
}


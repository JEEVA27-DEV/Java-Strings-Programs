package org.String;

public class MostRepeated {
	public static void main(String[] args) {

		String s = "jeeva";
		char mostrep = ' ';
		int mostfrq = 0;

		char ch[] = s.toCharArray();
		boolean b[] = new boolean[ch.length];
		for (int i = 0; i < ch.length; i++) {
			if (b[i] == false) {
				int count = 1;
				for (int j = i + 1; j < ch.length; j++) {
					if (ch[i] == ch[j]) {
						count++;
						b[j] = true;
					}
				}
				if(count>mostfrq) {
					mostfrq = count;
				    mostrep = ch[i];
				}
			}
		}
		System.out.println(mostrep);
	}
}

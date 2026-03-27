package com.inString.into;

public class Demo03 {
	
	public static void main(String[] args) {
		
		String str = "HELLO WORLD";
		
		char[] ch = str.toCharArray();
		
		
		char[] result = new char[ch.length];
		
		int start = 0;
		
		for (int i = 0; i <= ch.length; i++) {
			if(i == ch.length  || ch[i] == ' ') {
				int end = i-1;
				
				int k = start;
				
				while(end >= start) {
					result[k] = ch[end];
					k++;
					end--;
				}
				
				if(i < ch.length) {
					result[i] = ' '; 
				}
				
				start = i + 1;
			}
		}
		
		System.out.println(new String(result));
	}

}

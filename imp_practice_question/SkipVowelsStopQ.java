package com.imp_practice_question;

public class SkipVowelsStopQ {
	 public static void main(String[] args) {
	        for(char ch = 'A'; ch <= 'Z'; ch++){
	            if(ch == 'Q') break;
	            if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') continue;
	            System.out.println(ch);
	        }
	    }
}

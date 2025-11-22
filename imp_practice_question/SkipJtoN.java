package com.imp_practice_question;

public class SkipJtoN {
	 public static void main(String[] args) {
	        for(char ch = 'A'; ch <= 'Z'; ch++){
	            if(ch >= 'J' && ch <= 'N') continue;
	            System.out.println(ch);
	        }
	    }

}

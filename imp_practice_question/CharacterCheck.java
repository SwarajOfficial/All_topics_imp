package com.imp_practice_question;

public class CharacterCheck {
	  public static void main(String[] args) {
	        char ch = '#';

	        if(ch >= 'A' && ch <= 'Z')
	            System.out.println("Uppercase Letter");
	        else if(ch >= 'a' && ch <= 'z')
	            System.out.println("Lowercase Letter");
	        else if(ch >= '0' && ch <= '9')
	            System.out.println("Digit");
	        else
	            System.out.println("Special Character");
	    }
}

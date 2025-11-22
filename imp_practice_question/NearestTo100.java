package com.imp_practice_question;

public class NearestTo100 {
	 public static void main(String[] args) {
	        int a = 90, b = 110;

	        if(Math.abs(100 - a) < Math.abs(100 - b))
	            System.out.println(a + " is nearest to 100");
	        else
	            System.out.println(b + " is nearest to 100");
	    }
}

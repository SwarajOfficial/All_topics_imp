package com.imp_practice_question;

public class Fibonacci10Terms {
	 public static void main(String[] args) {
	        int a = 0, b = 1;

	        for(int i = 1; i <= 10; i++){
	            System.out.println(a);
	            int c = a + b;
	            a = b;
	            b = c;
	        }
	    }
	 
}

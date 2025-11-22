package com.imp_practice_question;

public class SumOfDigits {
	 public static void main(String[] args) {
	        int n = 4879, sum = 0;

	        while(n > 0){
	            sum += n % 10;
	            n /= 10;
	        }

	        System.out.println("Sum of digits = " + sum);
	    }

}

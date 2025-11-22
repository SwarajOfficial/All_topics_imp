package com.imp_practice_question;

public class Skip3Stop70 {
	 public static void main(String[] args) {
	        for(int i = 1; i <= 100; i++){
	            if(i == 70) break;
	            if(i % 3 == 0) continue;
	            System.out.println(i);
	        }
	    }
}

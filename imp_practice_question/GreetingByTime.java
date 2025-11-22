package com.imp_practice_question;

public class GreetingByTime {
	 public static void main(String[] args) {
	        int time = 15;

	        if(time >= 0 && time <= 11)
	            System.out.println("Good Morning");
	        else if(time <= 16)
	            System.out.println("Good Afternoon");
	        else if(time <= 20)
	            System.out.println("Good Evening");
	        else
	            System.out.println("Good Night");
	    }

}

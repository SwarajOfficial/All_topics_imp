package com.imp_practice_question;

public class TriangleValidity {
	public static void main(String[] args) {
        int a = 5, b = 6, c = 7;

        if(a + b > c && a + c > b && b + c > a)
            System.out.println("Valid Triangle");
        else
            System.out.println("Invalid Triangle");
    }

}

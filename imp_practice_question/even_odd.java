package com.imp_practice_question;

public class even_odd {
	public static void main(String[] args) {
		for (int i = 1; i <= 50; i++) {
			if (i % 2 == 0) {
				System.out.println(i + "even");
			} else {
				System.err.println(i + "odd");
			}
		}
	}

}

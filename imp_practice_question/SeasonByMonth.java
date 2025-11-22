package com.imp_practice_question;

public class SeasonByMonth {
	public static void main(String[] args) {
        int month = 6;

        if(month == 3 || month == 4 || month == 5)
            System.out.println("Summer");
        else if(month == 6 || month == 7 || month == 8 || month == 9)
            System.out.println("Rainy");
        else
            System.out.println("Winter");
    }

}

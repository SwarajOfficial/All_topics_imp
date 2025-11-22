package com.imp_practice_question;

public class SeniorCitizenCheck {
	public static void main(String[] args) {
        int age = 65;
        char gender = 'F';

        if(age > 60 && gender == 'F')
            System.out.println("Senior Woman Citizen");
        else if(age > 60 && gender == 'M')
            System.out.println("Senior Man Citizen");
        else
            System.out.println("Not a Senior Citizen");
    }

}

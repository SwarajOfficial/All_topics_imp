package com.imp_practice_question;

public class SalaryTax {
	 public static void main(String[] args) {
	        int salary = 75000;

	        if(salary < 50000)
	            System.out.println("No Tax");
	        else if(salary <= 100000)
	            System.out.println("Tax = " + (salary * 0.10));
	        else
	            System.out.println("Tax = " + (salary * 0.20));
	    }

}

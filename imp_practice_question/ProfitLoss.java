package com.imp_practice_question;

public class ProfitLoss {
	 public static void main(String[] args) {
	        int cp = 1000, sp = 1100;

	        if(sp > cp)
	            System.out.println("Profit = " + (sp - cp));
	        else if(cp > sp)
	            System.out.println("Loss = " + (cp - sp));
	        else
	            System.out.println("No Profit No Loss");
	    }
}

package com.oops.loanapp;

public class HomeLoan extends LoanImpl{

	public static void main(String[] args) {
		HomeLoan h1 = new HomeLoan();
		if(h1.getEmployeeSal() > 500000.0 && h1.getCibilScore() >= 300 && h1.getCibilScore()<=900) {
			System.out.println("Lets check more details for home loan !!");
			if(h1.isAadharValid()&&h1.isPanValid()&&h1.isPhonevalid()) {
				System.out.println("Congratulations!!! your home loan got approved");
				System.out.println("Your Home Loan ROI is : " + h1.getROI());
			}
			else {
				System.out.println("Something went wrong please recheck the details!!");
			}
		}
		else {
			System.out.println("your Home Loan got rejected!!");
		}

	}

}

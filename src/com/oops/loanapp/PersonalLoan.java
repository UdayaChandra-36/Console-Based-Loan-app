package com.oops.loanapp;

import java.util.Scanner;

//Child/Sub/Derived class
public class PersonalLoan extends LoanImpl{
	
	
	Scanner sc = new Scanner(System.in);
	void getPersonalLoanDocInfo() {
		System.out.println("All the documents have been received!!!");
	}
//	@Override
//	private Integer getOffer() {
//		return 0;
//	}
//	
	
	@Override
	void hello() {
		System.out.println("Hello from personal loan!!");
	}
	public static void main(String[] args) {
		System.out.println("welcome to personal Loan banking!!");	
		
		//scenario 2 : By using parent object and parent reference
		//we can access only parent class functionalities
		LoanImpl l1 = new LoanImpl();
		//Scenario 3 : By using child object and parent reference
		//we can access
		LoanImpl l2 = new PersonalLoan();
		l2.getClass();
		l2.hello();//DMD
		
		//Scenario 4 : By using parent object and child reference:
		//CE:Type mismatch: cannot convert from Loan to PersonalLoan
		//PersonalLoan l4 = new Loan(); 
		
		//Scenario:1 : By using child object and child reference 
		//We can access both parent and child functionalities
		System.out.println("Enter your salary : ");
		PersonalLoan p1 = new PersonalLoan ();
		double sal = p1.getEmployeeSal();
		int cibil = p1.getCibilScore();
		if(sal >= 100000.00 &&( cibil >= 300 && cibil <= 900)) {
			System.out.println("Let's Review your details more : ");
			
			if(p1.isAadharValid() && p1.isPanValid() && p1.isPhonevalid()) {
				System.out.println("Congratulations Your loan got approved");
				System.out.println("Your Loan interest is : " + p1.getROI());
				p1.getPersonalLoanDocInfo();
			}
			else {
				System.out.println("Something went wrong with personal details !! please re-check the detaila");
			}
		}
		
		else {
			System.out.println("Your loan got rejected");
		}
	}
	
	
}

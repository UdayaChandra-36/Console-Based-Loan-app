package com.oops.loanapp;

import java.util.Scanner;

//Parentclass/Super/Base
public class LoanImpl implements Loan {
	static Scanner sc = new Scanner(System.in);

	void hello() {
		System.out.println("Hello from Loan!!");
	}

	public static void main(String[] args) {

	}

	@Override
	public double getEmployeeSal() {

		double sal = sc.nextDouble();
		return sal;
	}

	@Override
	public int getCibilScore() {
		System.out.println("Enter your cibil Score : ");
		int CibilScore = sc.nextInt();
		return CibilScore;
	}

	private Integer getOffer() {
		return 0;
	}
	
	@Override
	public double getROI() {
		double Roi = 14.0;
		int cibil = getCibilScore();
		if (cibil > 800 && cibil <= 900) {
			System.out.println("Excellent : Strong credit profile, best loan terms.");
			Roi -= 5;
		} else if (cibil > 760 && cibil <= 800) {
			System.out.println("Very Good : High Approval chances, competitive Rates.");
			Roi -= 4;
		} else if (cibil > 700 && cibil <= 760) {
			System.out.println("Good: eligible for most loans, with decent terms");
			Roi -= 3;
		} else if (cibil > 600 && cibil <= 700) {
			System.out.println("Average:  May get loans but at higher interest");
			Roi -= 1;
		} else if (cibil >= 300 && cibil <= 600) {
			System.out.println("Poor : High risk, loan applications often rejected");
		} else {
			System.out.println("Invalid cibil score !");
		}
		return Roi;
	}

	@Override
	public boolean isAadharValid() {
		System.out.println("Enter your Aadhaar number : ");
		String aadhar = sc.next();
		boolean aadhaarstatus = aadhar.matches("[2-9]{1}[0-9]{11}");
		return aadhaarstatus;
	}

	@Override
	public boolean isPanValid() {
		System.out.println("Enter your pan card number");
		String pan = sc.next();
		boolean Pancardnum = pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
		return Pancardnum;
	}

	@Override
	public boolean isPhonevalid() {
		System.out.println("Enter your Phone Number : ");
		String Phone = sc.next();
		boolean phone = Phone.matches("[6-9]{1}[0-9]{9}");
		return phone;
	}

}

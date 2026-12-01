package inheritance;

import java.util.Scanner;


public class loanImpl {
	Scanner sc=new Scanner(System.in);
	
	
	boolean isPhoneValid() {
		System.out.println("enter your mobile number:");
		String mobile=sc.next();
		return mobile.length()==10 && mobile.matches("[6-9]{1}[0-9]{9}");
	}
	boolean isAadharValid() {
		System.out.println("enter your aadhar:");
		String aadhar=sc.next();
		return aadhar.length()==12 && aadhar.matches("[5-9]{1}[0-9]{11}");
	}
	boolean isPanValid() {
		System.out.println("enter your pan Number:");
		String pan=sc.next();
		return pan.length()==10 && pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
	}
	
	double getLoanInterest() {
		double interest=8.0;
		
		int cibile=getCibileScore();
		if(cibile>=300 && cibile<=549) {
			System.out.println("poor cibile Score; highly risk to approve your loan or approval with high interest..!");
			interest=interest+6.0;
	   }else if(cibile>=550 && cibile<=699) {
			System.out.println("fair-moderate; may face limitations in credit approval");
			interest=interest+4.0;
		}else if(cibile>=700 && cibile<=749) {
			System.out.println("good-low risk to approve your loan request..!");
			interest=interest+3.0;
		}else if(cibile>=750 && cibile<=900) {
			System.out.println("excellent-very low risk;high chances to approve your loan..!");
			interest=interest+2.0;
		}else {
			System.out.println("invalid cibile Score,can you connect with relationship your manager..!");
		}
		return interest;
	}
	
	int getCibileScore() {
		System.out.println("enter your cibile");
		int cibile=sc.nextInt();
		return cibile;
	}
	double getCustomerSalary() {
		System.out.println("enter your salary");
		double salary=sc.nextDouble();
		return salary;
	}
	int getCustomerAge() {
		System.out.println("enter your Age:");
		int age=sc.nextInt();
		return age;
	}
	public static void main(String[]args) {
		loanImpl l=new loanImpl();
		
		double salary=l.getCustomerSalary();
		int age=l.getCustomerAge();
		int cibile=l.getCibileScore();
		
		if(salary>=800000 && age>=26 && cibile>=300 && cibile<=900) {
			System.out.println("basic information is validated and check personal deatils..");
			if(l.isPhoneValid() && l.isAadharValid() && l.isPanValid()) {
				System.out.println("Details are coorect and loan got approval");
			}else {
				System.out.println("something went wrong..!");
			}
		}else {
			System.out.println("your not eligible for this loan and  yor loan got rejected..;try after 6 months..!");
		}
		
	}
}

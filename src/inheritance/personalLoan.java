package inheritance;

public class personalLoan extends loan {
	
	
	public static void main(String[]args) {
		personalLoan p=new personalLoan();
		
		double salary=p.getCustomerSalary();
		int age=p.getCustomerAge();
		int cibile=p.getCibileScore();
		
		
		if(salary>=900000 && age>=22 && cibile>=300 && cibile<=900) {
			System.out.println("basic information is validated and check personal deatils..");
			if(p.isPhoneValid() && p.isAadharValid() && p.isPanValid()) {
				System.out.println("Details are coorect and loan got approval");
				System.out.println("your loan of interest:"+p.getLoanInterest());
				//p.getPersonalLoan();
			}else {
				System.out.println("something went wrong..!");
			}
		}else {
			System.out.println("your not eligible for this loan and  yor loan got rejected..;try after 6 months..!");
		}
		
	}
}



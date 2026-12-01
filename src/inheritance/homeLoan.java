package inheritance;

public class homeLoan extends loan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("-----home loan banking----");
		
		homeLoan h=new homeLoan();
		double salary=h.getCustomerSalary();
		int age=h.getCustomerAge();
		int cibile=h.getCibileScore();
		
		
		if(salary>=900000 && age>=22 && cibile>=300 && cibile<=900) {
			System.out.println("basic information is validated and check personal deatils..");
			if(h.isPhoneValid() && h.isAadharValid() && h.isPanValid()) {
				System.out.println("Details are coorect and Home loan got approval");
				System.out.println("your loan of interest:"+h.getLoanInterest());
				//p.getPersonalLoan();
			}else {
				System.out.println("something went wrong..!");
			}
		}else {
			System.out.println("your not eligible for Home loan and  yor Home loan got rejected..;try after 6 months..!");
		}

		System.out.println("Details are coorect and Home loan got approval");

	}

}

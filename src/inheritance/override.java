package inheritance;


class shiva{
	void propertiesp() {
		System.out.println("2cr+1kg gold");
	}
	void marrige() {
		System.out.println("wife,wife2");
	}
}
class ganesh extends shiva{
	@Override
	void marrige() {
		System.out.println("sree,sree2");
	}
	
}
public class override {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ganesh s=new ganesh();
		s.propertiesp();
		s.marrige();
		
		
	}

}

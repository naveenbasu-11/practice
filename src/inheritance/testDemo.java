package inheritance;

 class vechile {
	int speed=50;
	void display() {
		System.out.println("vechile speed");
	}
}
 class car extends vechile{
	int speed=100;
	@Override
	void display() {
		System.out.println("car speed");
	}
 }
 public class testDemo{
 public static void main(String[]args) {
   vechile v=new car();
   System.out.println(v.speed);
   v.display();
   
 }
 }

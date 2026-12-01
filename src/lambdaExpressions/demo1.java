package lambdaExpressions;


  interface In1{
	  void method1();
  }
  
 

	
	
	  
  
public class demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		In1 i=()-> {
			System.out.println("Lamda expressions..!");
		};
		i.method1();
	}

}

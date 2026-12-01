package inheritance;


class person{
	 String name;
	 int age;
	person(String name,int age){
		this.name=name;
		this.age=age;
	}
}

class student extends person{
	String college;
	student(String name,int age,String college){
		super(name,age);
		this.college=college;
	}
	
	void display() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("College:"+college);
	}
}
public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student s=new student("naveen",22, "Sri indu college");
		s.display();
	}

}

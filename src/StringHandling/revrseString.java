package StringHandling;

import java.util.Scanner;

public class revrseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=sc.nextLine();
		String rev="";
		
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			rev=c+rev;
		}
		System.out.println("Reverse Order:"+rev);
		
		if(str.equalsIgnoreCase(rev)) {
			System.out.println("Palindrome");
		}else {
			System.out.println("not palindrome");
		}
		
	}

}

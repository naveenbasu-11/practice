package StringHandling;

import java.util.Scanner;

public class StringToChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String str1=sc.nextLine();
		
		char[] arr=str1.toCharArray();
		
		for(char word:arr) {
			System.out.println(word);
		}

	}

}

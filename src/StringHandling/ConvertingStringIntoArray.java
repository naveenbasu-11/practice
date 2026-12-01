package StringHandling;

import java.util.Scanner;

public class ConvertingStringIntoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String ");
		String str1=sc.nextLine();
		String[] arr=str1.split(" ");
		for(String word:arr) {
			System.out.println(word);
		}
	}

}

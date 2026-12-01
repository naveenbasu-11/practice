package StringHandling;

import java.util.Arrays;
import java.util.Scanner;

public class anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a first String:");
		String str1=sc.next();
		System.out.println("Enter a second String:");
		String str2=sc.next();
		
//		if(str1.length()==str2.length()) {
//			System.out.println("given String is Anagram");
//		}else {
//			System.out.println("given String is not Anagram");
//		}
		
		char[] ch1=str1.toCharArray();
		char[] ch2=str2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(Arrays.equals(ch1, ch2)) {
			System.out.println("The given String is Anagram");
			
		}else {
			System.out.println("not anagram");
		}
		
	}

}

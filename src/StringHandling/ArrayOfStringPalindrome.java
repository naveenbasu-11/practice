package StringHandling;

import java.util.Scanner;

public class ArrayOfStringPalindrome {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);

		String[] arr= {"madam", "hello", "civic"};
		
		for(int i=0;i<arr.length;i++) {
			String str=arr[i];
			String rev="";
			
			for(int j=str.length()-1;j>=0;j--) {
				rev=rev+str.charAt(j);
			}
			if(str.equals(rev)) {
				System.out.println(str + "=true");
			}else {
				System.out.println(str + "=False");
			}
		}

	}
}

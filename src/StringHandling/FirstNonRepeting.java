package StringHandling;

import java.util.Scanner;

public class FirstNonRepeting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String str=sc.next();
		
		for(int i=0;i<str.length();i++) {
			int count=0;
			char ch=str.charAt(i);
			
			for(int j=0;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					count++;
				}
			}
			
			if(count==1) {
				System.err.println("first non repeating character:"+str.charAt(i) + " ");
				break;
			}
		}
	}

}

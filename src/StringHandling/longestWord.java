package StringHandling;

import java.util.Scanner;

public class longestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String str=sc.nextLine();
		
		String [] words=str.split(" ");
		
		String longest="";
		String second="";
		
		for(int i=0;i<words.length;i++) {
			if(words[i].length()>longest.length()) {
				second=longest;
				longest=words[i];
			}else if(words[i].length()>second.length()) {
				second=words[i];
			}
		}
		System.out.println("longest:" + longest + "=" +longest.length());
		System.out.println("second:" + second + "=" +second.length());
	}

}

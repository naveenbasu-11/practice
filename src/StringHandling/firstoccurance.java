package StringHandling;

import java.util.Scanner;

public class firstoccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String str=sc.next();
		
		for(int i=0;i<str.length();i++) {
			int count=0;
			char ch=str.charAt(i);
			
			boolean counted=false;
			
			for(int k=0;k<i;k++) {
				if(str.charAt(k)==ch) {
					counted=true;
					break;
				}
			}
				if(counted) {
					continue;
				}
				for(int j=0;j<str.length();j++) {
					if(ch==str.charAt(j)) {
						count++;
					}
			}
				System.out.println(ch+ "=" +count);
		}
		
	}

}

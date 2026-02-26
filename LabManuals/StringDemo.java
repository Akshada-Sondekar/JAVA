package String.LabManuals;

import java.util.Scanner;

public class StringDemo {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your string: ");
		String original = sc.nextLine();
		StringBuffer str=new StringBuffer(original);
		str.reverse();
		
		System.out.println("Original String is: "+original);
		System.out.println("Reversed String is: "+str.toString());
		
		sc.close();
		
	}
}

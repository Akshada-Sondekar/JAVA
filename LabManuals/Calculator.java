package String.LabManuals;

import java.util.Scanner;

public class Calculator {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your 1st number: ");
		double x=sc.nextDouble();
		
		System.out.println("Enter your 2nd number: ");
		double y=sc.nextDouble();
		
		System.out.println("Enter your choice(Add, Sub, Mul, Div): ");
		String input=sc.next();
		
		String operation = input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
		double result=0;
		
		switch(operation) {
		case "Add":
			result=x+y;
			break;
		case "Sub":
			result=x-y;
			break;
		case "Mul":
			result=x*y;
			break;
		case "Div":
            if (y != 0) {
                result = x / y;
            } else {
                System.out.println("Error: Division by zero.");
                return;
            }
            break;
        default:
            System.out.println("Invalid operation entered.");
            return;
		}
		System.out.println("RESULT: "+result);
		sc.close();
	}
}

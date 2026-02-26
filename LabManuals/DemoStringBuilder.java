package String.LabManuals;

import java.util.Scanner;

public class DemoStringBuilder {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your initial string: ");
		String str=sc.next();
		StringBuilder sb = new StringBuilder(str);
        System.out.println("Starting with: " + sb);
		
		sb.append(" Programming");
        System.out.println("After append: " + sb);
        
        if (sb.length() >= 5) {
            sb.insert(5, "Core ");
        }
        System.out.println("After insert: " + sb);
        
        if (sb.length() >= 4) {
            sb.replace(0, 4, "Advanced");
        }
        System.out.println("After replace: " + sb);
        
        if (sb.length() >= 13) {
            sb.delete(8, 13);
        }
        System.out.println("After delete: " + sb);
        
        sb.reverse();
        System.out.println("After reverse: " + sb);
        
        
        System.out.println("Current Capacity: " + sb.capacity());
        
        sc.close();
		
	}
}


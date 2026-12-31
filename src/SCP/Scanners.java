package SCP;

import java.util.Scanner;

public class Scanners {
	public static void main (String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name:");
		String name=sc.nextLine();
		System.out.println("My name is:"+name);
		System.out.println("Enter age:");
		int age=sc.nextInt();
		System.out.println("My age is:"+age);
		
		System.out.println("Enter value 1:");
		double value1=sc.nextDouble();
		System.out.println("Enter value 2:");
		double value2=sc.nextDouble();
		double result=value1+value2;
		System.out.println("addition is:"+result);
		sc.close();
	}

}

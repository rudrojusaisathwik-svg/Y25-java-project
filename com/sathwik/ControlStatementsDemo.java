package com.sathwik;

import java.util.Scanner;

public class ControlStatementsDemo {

	public static void main(String[] args) 
	{
		int a,b;
		String name;
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter a value:");
		a=s1.nextInt();
		System.out.println("Enter b value:");
		b=s1.nextInt();
		System.out.println("Enter  ur Name :");
		name=s1.nextLine();
		System.out.println("Entered Name is="+name);
		System.out.println("First Number is="+a);
		System.out.println("First Number is="+b);
		if (a<b)
		
			System.out.println("a is smaller than b");
		else if (b<a)
			System.out.println("b is smaller than a");
		if(a>0)
			System.out.println("a is possitive");
		if(a<0)
			System.out.println("a is negative");
		else
			System.out.println("a is zero");
		//else if ladder
		if(a==1)
			System.out.println("Day is Monday");
		else if(a==2)
		System.out.println("Day is Tue");
		else if(a==3)
		System.out.println("Day is Wed");
		else if(a==4)
		System.out.println("Day is Thu");
		else if(a==5)
		System.out.println("Day is Fri");
		else if(a==6)
		System.out.println("Day is Sat");
		else if(a==7)
			System.out.println("Day is Sun");
		else 
			System.out.println("Invalid day");
		
		
	}

}

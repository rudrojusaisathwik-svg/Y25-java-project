package com.sathwik;

import java.util.Scanner;

public class ontrolsStatementsDemo 
{
	public static void main(String[] args) 
	{
		int a,b;
		String name;
		
    Scanner s1=new Scanner(System.in);  
    System.out.println("Enter ur name :");
    name=s1.nextLine();
    System.out.println("Enter a value");
    a=s1.nextInt();
    System.out.println("Enter b value");
    b=s1.nextInt();
    System.out.println("First Number is="+a);
    System.out.println("Second Number is="+b);
    System.out.println("Entered Name is :"+name);
    if(a<b)
    	System.out.println(a+" is smaller than"+b);
    else
    	System.out.println(b+" is smaller than"+b);
     if(a>0)
    	System.out.println(a+" is positive");
    else
    	System.out.println(a+" is negative");
    if(a==1)
    	System.out.println("Day is Monday");
    else if(a==2)
    	System.out.println("Day is Tue");
    else if(a==3)
    	System.out.println("Day is Wed");
    else if(a==4)
    	System.out.println("Day is Thurs");
    else if(a==5)
    	System.out.println("Day is Fri");
    else  if(a==6)
    	System.out.println("Day is Sat");
    else if(a==7)
    	System.out.println("Day is Sun");
    else
    	System.out.println("Invalid day");
    	
		

	}

}

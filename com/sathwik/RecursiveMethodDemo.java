package com.sathwik;

import java.util.Scanner;

public class RecursiveMethodDemo 
{
	static long factorial(long n)
	{
		if(n==0)
			return 1;
		else
		return n*factorial(n-1);
	}

	public static void main(String[] args) 
	{

		Scanner s1=new Scanner(System.in);
		System.out.println("Enter no to which we want to find Factorial:");
		long=s1.nextLong();
		long result=factorial(result);
		System.out.println("Factorial of"+result+"is:"+result);
        long n=s1.nextInt();
	
	}

}

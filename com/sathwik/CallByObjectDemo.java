package com.sathwik;

import java.util.Scanner;


class SampleObject
{
	int num1,num2;
	void swap2(SampleObject obj1)
	{
		int temp;
		temp=obj1.num1;
		obj1.num1=obj1.num2;
		obj1.num2=temp;
		
		
		
		
	}
}


public class CallByObjectDemo 
{

	public static void main(String[] args)
	{
		SampleObject obj1=new SampleObject();
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter First Number:");
		obj1.num1=s1.nextInt();
		System.out.println("Enter Second Number:");
		obj1.num2=s1.nextInt();
		System.out.println("Before swap");
		System.out.println(obj1.num1+"\t"+obj1.num2);
		//call by reference
		System.out.println("After swap:");
		System.out.println(obj1.num2);
		

	}

}

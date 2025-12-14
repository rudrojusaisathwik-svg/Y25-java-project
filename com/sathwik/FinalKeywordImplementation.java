package com.sathwik;
public class FinalKeywordImplementation 
{
	public static void main(String[] args) 
	{
		int a=10,b;
		System.out.println("Open file");
		System.out.println("a="+a);
		try
		{
		//Exception occurred
		b=a/2;
		System.out.println("b="+b);
		}
		catch(ArithmeticException ae) 
		{
			System.out.println(ae);
			System.out.println("divide number by zero is invalid");
		}
		try {
			int s[]= new int[] {10,20,3};
			s[5]=100;
			System.out.println(s[5]);
		}
		catch(ArrayIndexOutOfBoundsException aie)
		{
			
		}
		finally 
		{
			System.out.println("Close file");
		}
	
	}

}

package com.sathwik;

public class StaticBlockDemo 
{
	
		void display()
		{
			System.out.println("it is static method 1");
		}
		static
		{
			System.out.println("it is static block 1");
		}

	public static void main(String[] args)
	{
		System.out.println("it is static method 1");
		StaticBlockDemo s1=new StaticBlockDemo();
		s1.display();
		s1.display();
		System.out.println();
	
	}

}

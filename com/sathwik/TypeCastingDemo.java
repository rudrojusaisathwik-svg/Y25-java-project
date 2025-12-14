package com.sathwik;

public class TypeCastingDemo {

	public static void main(String[] args) 
	{
		int a=10;
		double b=20.56;
		//by the user
	    //type cast -explict oe external type conversion
		a=(int)b;
		//int-double
		//java compiler -intelict-internal type conversion
		b=a;
		System.out.println(a);
		System.out.println(b);
		

	}

}

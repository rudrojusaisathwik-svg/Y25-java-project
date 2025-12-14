package com.sathwik;
class Calculate
{
	void calculate(int x)
	{
		System.out.println("square of x="+(x*x));
	}
}
class Calculate2 extends Calculate
{
	void calculate(int x)
	{
		System.out.println("Square root="+Math.sqrt(x));
	}
}
public class DynamicPolyImplement 
{
	public static void main(String[] args)
	{
		Calculate2 obj1=new Calculate2();
		obj1.calculate(25);
	

	}

}

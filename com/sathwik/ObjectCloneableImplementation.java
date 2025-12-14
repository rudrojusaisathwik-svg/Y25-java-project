package com.sathwik;
class Emp1 
{
	void display()
	{
		System.out.println("cloning of objects creation");
	}
	Object myclone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}

public class ObjectCloneableImplementation 
{

	public static void main(String[] args) throws CloneNotSupportedException 
	{
		Emp1 e1=new Emp1();
		e1.display();
		//clonable object for Emp1 class
		Emp1 e2=(Emp1)e1.myclone();
		e2.display();

	}

}

package com.sathwik;
class Employee
{
	String name="Minakshi";
	int age=27;
	double sal=10000.56;
	//default constructor
	Employee()
	{
		System.out.println("this is default constructor:");
		System.out.println("name is:"+this.name);
		System.out.println("age is :"+this.age);
		System.out.println("sal is:"+this.sal);
	}
		
			Employee(String name,int age,double sal)
			{
				//left side instance variable
				//right side parameter
				this.name=name;
				this.age=age;
				this.sal=sal;
				System.out.println("name is:"+this.name);
				System.out.println("age is :"+this.age);
				System.out.println("sal is:"+this.sal);
				this.display();
				
				
			}
	
	void display()
	{
		System.out.println("name is:"+this.name);
		System.out.println("age is :"+this.age);
		System.out.println("sal is:"+this.sal);
	}
	
}

public class ConstructorDemo 
{

	public static void main(String[] args) 
	{
		Employee e1=new Employee();
		Employee e2=new Employee("Balayyah",62,1000.56);
		

	}

}

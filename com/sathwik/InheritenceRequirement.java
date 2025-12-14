package com.sathwik;
class Teacher
{
	int id;
	String name;
	double sal;
	public int getId() 
	{
		return id;
	}
	public void setId(int id) 
	{
		this.id = id;
	}
	public String getName() 
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public double getSal() 
	{
		return sal;
	}
	public void setSal(double sal) 
	{
		this.sal = sal;
	}
	
	
}
class Student
{
	int id;
	String name;
	double marks;
	public int getId() 
	{
		return id;
	}
	public void setId(int id) 
	{
		this.id = id;
	}
	public String getName() 
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public double getMarks() 
	{
		return marks;
	}
	public void setMarks(double marks)
	{
		this.marks = marks;
	}
	
}
public class InheritenceRequirement 
{
	public static void main(String[] args) 
	{
		Teacher t1=new Teacher();
		t1.setId(1234);
		t1.setName("Minakshi");
		t1.setSal(1000.56);
		System.out.println("id ="+t1.getId());
		System.out.println("name="+t1.getName());
		System.out.println("salary="+t1.getSal());
	}

}

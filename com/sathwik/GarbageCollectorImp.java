package com.sathwik;
class Garbage
{
	void display()
	{
		System.out.println("implementation of Garbage collector");
		
	}
	@Override
	protected void finalize() throws Throwable
	{
		super.finalize();
		System.out.println("Removed un referned object(g2)");
	}
	
}

public class GarbageCollectorImp {

	public static void main(String[] args) 
	{
	    Garbage g1=new Garbage();
	    g1.display();
	    Garbage g2=new Garbage();
	    g2.display();
	    //make g2 object as un refrenced
	    g2=null;
	    //call garbage collector
	    System.gc();
	    g2.display();

	}

}

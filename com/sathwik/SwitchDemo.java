package com.sathwik;

import java.io.DataInputStream;

public class SwitchDemo 
{

	public static void main(String[] args)throws Exception
	{
		
		int a;
		DataInputStream dis=new DataInputStream(System.in);
		System.out.println("Enter a value");
		a=Integer.parseInt(dis.readLine());
		switch (a)
		{
		default:System.out.println("Day is Invalid");
		break;
		case 1:{System.out.println("Day is Monday");
		System.out.println("It is my favorite Day");
		break;}
		case 2:{System.out.println("Day is Tuesday");
		System.out.println("It is my favorite Day");
		break;}
		case 3:{System.out.println("Day is Wednesday");
		System.out.println("It is my favorite Day");
		break;}
		case 4:{System.out.println("Day is Thursday");
		System.out.println("It is my favorite Day");
		break;}
		case 5:{System.out.println("Day is Friday");
		System.out.println("It is my favorite Day");
		break;}
		case 6:{System.out.println("Day is Saturday");
		System.out.println("It is my favorite Day");
		break;}
		case 7:{System.out.println("Day is Sunday");
		System.out.println("It is my favorite Day");
		break;}
		case 8:System.out.println("Day is Invalid");
		System.out.println("It is my Dummy Day");
		}
		System.out.println("it is out of switch block");

	}
	

}

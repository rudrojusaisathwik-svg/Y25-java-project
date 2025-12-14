package com.sathwik;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
public class WriteDataIntoFileImpl 
{
	public static void main(String[] args)throws Exception 
	{
		DataInputStream dis=new DataInputStream(System.in);
		System.out.println("Enter Data from kb to write into file");
		char ch;
		try
		{
			FileOutputStream fos=new FileOutputStream("minu.txt",true);
			
		while((ch=(char)dis.read())!='@')
		{
		fos.write(ch);
		}
		fos.close();
	}
		catch (Exception e)
		{
			//TODO: handle exception
		}
		finally
		{
			System.out.println("file created with content");
			
		}
		dis.close();
		//read data from file
		System.out.println("File content is:");
		try
		{
			FileInputStream fis=new FileInputStream("minu.txt");
			int ch1;
			while(( ch1=fis.read())!=-1)
					{
			System.out.println((char)ch1);
					}
			fis.close();
			
		}
		catch (Exception e)
		{
			//TODO: handle exception
		}
		finally
		{
			dis.close();
			System.out.println("File Reading Completed");
		}
	}
		
}



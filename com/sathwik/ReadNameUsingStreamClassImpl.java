package com.sathwik;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReadNameUsingStreamClassImpl {

	public static void main(String[] args) throws IOException
	{
		BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter name:");
		String name=br.readLine();
		System.out.println("Entered name ="+name);

	}

}

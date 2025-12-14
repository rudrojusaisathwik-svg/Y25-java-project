package com.sathwik;

public class TwodimentionalArrayDemo {

	public static void main(String[] args) 
	{
		int a[][]= {{10,20,30},{40,50,60},{60,70,80}};
		System.out.println("Array elements are :");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(a[i][j]+"\t");
			}
			System.out.println();
		}
		{
			int b[][]= {{1,2,3},{4,5,6},{6,7,8}};
			System.out.println("Array elements are :");
			for(int i=0;i<3;i++)
			{
				for(int j=0;j<3;j++)
				{
					System.out.print(b[i][j]+"\t");
				}
				System.out.println();
			}
	}

	}
}
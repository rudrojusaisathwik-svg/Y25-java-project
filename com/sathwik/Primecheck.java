package com.sathwik;

import java.util.Scanner;

public class Primecheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
				System.out.println("Enter a number:");
		int num = sc.nextInt();
		 boolean isPrime = true;
		  // handle numbers less than 2
		 if (num<2) {
			 isPrime = false;
		 }else {
			 // check Divisibility from 2 to Num -1 (basic method)
			 for (int i = 2;i<num;i++) {
				 if (num == 2) break;
				 if(num %i==0) {
					 isPrime = false;
					 break;
				 }
			 }
			 
		 }
				//output
		 if (isPrime)
			 System.out.println(num + " is a prime number.");
		 else
			 System.out.println(num + " is not a prime number.");
		 sc.close();

	}

}

package com.sathwik;

import java.util.Scanner;

public class LoopControlStatementsDemo {
    public static void main(String[] args) {
        int i;
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter i value:");
        i = s1.nextInt();

        do {
            // This inner while loop was the source of the infinite loop.
            // If the intention was to process 'i' while it's less than 10,
            // the logic needs to be within this block, and 'i' needs to be modified.
            // For now, it's removed to prevent the infinite loop.
            // If a specific action is intended here, it should be added.

            System.out.println("samantha");
            i++;
            System.out.println("end of the loop");
        } while (i < 10); // Added the missing while condition for the do-while loop
        s1.close(); // It's good practice to close the Scanner
    }
}
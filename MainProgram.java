package com.codegnana.javaapp02022026.program;

import java.util.Scanner;

import com.codegnana.javaapp02022026.mathematics.Division;

public class MainProgram{
	
	  public static void main(String[] args) {
		  
		System.out.println("Main Started");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number 1:");
		int num1 = sc.nextInt();
		
		System.out.println("Enter number 2:");
		int num2 = sc.nextInt();
		
		
		Division division = new Division(num1,num2);
		division.divisionOperation();
		System.out.println("Main ended");
	  }
}
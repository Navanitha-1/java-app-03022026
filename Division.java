package com.codegnana.javaapp02022026.mathematics;

public class Division{
		int num1;
		int num2;
		
		public Division(int num1,int num2){
			this.num1 = num1;
			this.num2 = num2;
		}

	public int divisionOperation(){
		System.out.println("Division Started");
		
		int result = 0;
		try{
			result = num1 / num2;
		}
		catch(ArithmeticException arithmeticException){
			System.out.println("cannot divide by 0");
		}

		System.out.println("Division result " +result);
		
		System.out.println("Division ended");
		
		
		return result;
	}
}
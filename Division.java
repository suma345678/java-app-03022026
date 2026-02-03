package com.codegynan.Day11.mathematics;

public class Division{
		int num1,num2;

	public int divisionOperation(){
		System.out.println("Division Started");
		
		int result = 0;
		try{
	    result = num1 / num2;
		}
		catch(ArithmeticException arithmeticException){
		}

		System.out.println("Division result " +result);
		
		System.out.println("Division ended");
		
		
		return result;
	}
}
	

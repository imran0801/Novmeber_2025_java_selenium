package com.basicprograms.java;

public class Factroial_Number {

	public static void main(String[] args) {
				
		factor(4);
		
	}
	private static void factor(int num) 
	{
	
		int fact =1;
		for(int i=1;i<=num;i++)
		{
			fact = fact*i;
			
		}
		
		System.out.println(fact);
		
	}

		
	}





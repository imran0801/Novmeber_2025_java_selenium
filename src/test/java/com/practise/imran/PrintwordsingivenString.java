package com.practise.imran;

public class PrintwordsingivenString {

	public static void main(String[] args) {

		String s = "Welcome to Bangalore";
			String[]words = s.split(" ");
			for(String sw : words)
			{
				System.out.println(sw);
			}

	}

}

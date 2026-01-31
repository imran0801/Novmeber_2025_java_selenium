package com.practise.imran;

public class String_reverse {

	public static void main(String[] args) {
		
		String s = "Welcome to Bangalore";
		StringBuffer sb = new StringBuffer(s);
		s = sb.reverse().toString();
		System.out.println(s);

	}

}

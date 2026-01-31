package com.basicprograms.java;

import org.apache.poi.util.SystemOutLogger;

public class LinearSearch {

	public static void main(String[] args) 
	{
		int key = 100;
		int[] arr = {1, 4, 8, 90, 45, 34, 78};
		
		int r = lsearch(arr, key);
		if(r==-1)
		{
			System.out.println("key is not present");
		}
		else
		{
		System.out.println("key is present" + " " + r);
		}
		
	}
	
	public static int lsearch(int[] arr, int key)
	{

		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]==key)
			{
				
			return i;
						
			}
				
		}
		return -1;

	
}
	
}





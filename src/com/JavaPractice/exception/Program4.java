package com.JavaPractice.exception;

public class Program4 {
	
	public static void main (String [] args) {
		System.out.println("Execption Start");
		
		int fNumber = 9;
		int sNumber =0;
		
	    try {
		int result = fNumber/sNumber;
		System.out.println(result);
	    }
	    catch(ArithmeticException ae)
	    {   
	   System.out.println(ae.getMessage()+ ae.toString());
	    }
	    System.out.println("Exception End");
	}

}

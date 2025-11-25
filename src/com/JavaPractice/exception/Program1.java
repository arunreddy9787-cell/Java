package com.JavaPractice.exception;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;

public class Program1 {
	
	public static void main(String[] args) throws FileNotFoundException, IOException {
		System.out.println("program execution start");
		int fNumber = 9;
		int sNumber = 0;
		int result=0;
		
//		File file = new File("D:/resume.docx");
//		FileInputStream fis =new FileInputStream (file);
//		System.out.println(fis);
//		
	try {
		result = fNumber/sNumber;
	}
	catch(ArithmeticException ae) {
//		System.out.println(ae.toString());
		System.out.println(ae.getMessage());
//		System.out.println(Arrays.toString(ae.getStackTrace()));
////		throw ae;
		
	}
	finally{
		System.out.println("finally block ");
		
	}
		
		System.out.println("output is:" + result);
		
		System.out.println("program execution end");
		
		
	}
	public static void method2() {
		method1();
	}
	
	//stacktrace
	/*
	 * Exception name - java.lang.ArithmeticException:
	 * Exception message - / by zero
	 * Which line number - Program1.java:24
	 * Method info - Program1.java:6
	 */
	
	public static void method1() {
		
		
	}

}

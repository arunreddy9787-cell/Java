package com.JavaPractice.collectionPractice;

import java.util.*;

public class SPractice {

	public static void main(String[] args) {
     /*
      * LIFO - Last in first out - Stack
      * FIFO - First in first out - Queue
      * 
      * Stack is a class in java which implements the list interface and extends the vector class and also represents the LIFO principle.
      */
       
		Stack<String> books = new Stack<>();
		books.push("Red");
		books.push("Black");
		books.push("White");
		
//		//books.clear();
//		//books.remove("Red");
//		//System.out.println(books.get(2));
//		  System.out.println(books.peek());
//		  System.out.println(books);
//		  System.out.println(books.pop());
		  System.out.println(books);
//	      System.out.println(books.search("White"));
//		
	}

}

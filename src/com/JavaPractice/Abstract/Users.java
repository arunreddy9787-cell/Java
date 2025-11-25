package com.JavaPractice.Abstract;

public class Users {
	
	public static void main(String [] args) {
		
		Laptop obj=new Lenovo();
		obj.copy();
		obj.cut();
		obj.keyboard();
		obj.paste();
		
		
		Laptop obj1= new Hp();
		obj1.copy();
		obj1.cut();
		obj1.paste();
		obj1.keyboard();
	}

}

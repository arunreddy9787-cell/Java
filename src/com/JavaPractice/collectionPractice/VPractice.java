package com.JavaPractice.collectionPractice;

import java.util.*;

//Vector
public class VPractice {
	
	public static void main (String[] args) {
		
		Object[] arr = new Object[] {2,4,6,10,12};
		Vector<Integer> v1 = new Vector<>();
		v1.add(19);
//		Vector v1 = new Vector(20);
//		v1.add("Kiran");
//		v1.add("jeevan");
//		v1.add(0, "Raj");
//		
//		Vector v2 = new Vector();
//		v2.add("Ramesh");
//		v2.add("Suresh");
//	    v1.addAll(0,v2);
//		//System.out.println(v1.get(2));

//      	System.out.println(v1);
//		v1.remove(0);
//        v1.set(1, "AK");
//        System.out.println(v1.containsAll(v2));
//        System.out.println(v1.get(1));
//    	System.out.println(v1.lastIndexOf("Raj"));
//    	Object [] arr = v1.toArray();
//    	System.out.println(Arrays.toString(arr));
		System.out.println(v1.size());
		System.out.println(v1.capacity());
	}
}
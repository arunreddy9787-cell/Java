package com.JavaPractice.collectionPractice;

import java.util.*;
import java.util.Map.Entry;

public class MPractice {

	public static void main(String[] args) {
		//Creation of a map
		Map<Integer, String> m = new Hashtable<>();
		
		//Addition of elements into the map
		m.put(50050, "Hyderabad");
		m.put(60010, "Chennai");
		m.put(12345, "Delhi");
		
		//Retrieval of keys from the map
//		Set<Integer> keys=m.keySet();
//		for(Integer key:keys) {
//			System.out.println(key);
//		}
//		System.out.println();
//		
		//Retrieval of values from the map
//		Collection<String> values=m.values();
//		for(String value: values) {
//			System.out.println(value);
//		}
		
		//Retrieval of value from the map based on key
//    	//System.out.println(m.get(12345));
    	
//         System.out.println();
//        
//		for(Integer key:keys) {
//			System.out.println(key + " >>> " + m.get(key));
//		}
//	    System.out.println(m);
//		
		//Deletion of element from the map
//        m.remove(60010);
//		
		//Verification of key in the map
//		System.out.println(m.containsKey(12345));
//		System.out.println(m.containsKey(1234)); 
//		
		//Verification of value in the map
//		System.out.println(m.containsValue("Hyderabad"));
//		System.out.println(m.containsValue("AMR")); 
//     	System.out.println(m);
		
		//Updation of the key and value in the map
//		m.put(50050,"Banglore");
//		m.putIfAbsent(500501, "Banglore");
//		m.replace(12345, "Mumbai");
//		System.out.println(m);
//		
//		System.out.println(m.size());
//		m.clear();
//		System.out.println(m);
		
		//Entry set is given the key and values
	  Set<Entry<Integer, String>> entries=  m.entrySet();
	  for(Entry<Integer, String> entry:entries) {
		  Integer key = entry.getKey();
		  String value = entry.getValue();
		  System.out.println(key + " >>>> " + m.get(key));
	  }
	}

}
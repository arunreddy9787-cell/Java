package com.JavaPractice.collectionPractice;

import java.util.*;

public class LLPractice {

	public static void main(String[] args) {
		//List<Integer> ll= new LinkedList<>();
		ArrayList<String> a1 = new ArrayList<>();
		a1.add("S1");
		a1.add("S2");
     LinkedList<String> ll= new LinkedList<>();
	    ll.add("Y1");
	    ll.add("Y2");
	    ll.add("Y3");
	    ll.add(1,"YY");
	    ll.addAll(0,a1);
	    ll.remove(1);
	    System.out.println(ll);
		
	}

}

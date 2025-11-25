package com.JavaPractice.collectionPractice;

import java.util.*;

public class ALPractice {
	
	public static void main(String[] args) {
        Integer[] arr = new Integer[] {1,2,3,4,5};
		ArrayList<Integer> al1 = new ArrayList<>(Arrays.asList(arr));
//		ArrayList<Integer> al1 = new ArrayList<>();
		al1.add(4);
		
		System.out.println(al1);
		System.out.println(al1.size());
		System.out.println();
//		Collections.synchronizedList(al1);

    }
}

package com.JavaPractice.arrays;

public class forEach {

	public static void main(String[] args) {
		int [][] arr = {
				{1,2,3},
				{1,3,4,8},
				{1,5}
				};
		int sum =0;
		int noOfElements=0;
		for(int[] single:arr) {
			for(int values:single) {
//				System.out.print(values + " ");
				sum += values;
				noOfElements++;
			}
			System.out.println(sum);
			System.out.println(sum/noOfElements);
		}

	}

}

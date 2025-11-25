package com.JavaPractice.arrays;

public class TwoDimensionalArray {

	public static void main(String[] args) {
//		int[][] arr = {{1,2},{3,4},{5,6}};
//		int size=0;
		int[][] arr = new int[3][2];
		arr[0] = new int[]{1,2};
		arr[1] = new int[]{4,6};
		arr[2] = new int[]{7,9};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}
}
////jagged Array
//		int [][] arr= new int[3][];
//		arr[0] = new int[2];
//		arr[1] = new int[4];
//		arr[2] = new int[3];
//		
//		
//	}
//}

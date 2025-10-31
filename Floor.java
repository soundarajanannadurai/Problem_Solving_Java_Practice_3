/*
 * to return the sum of quotient of all pairs of array.
 */
package com.HandsOnappln;
import java.util.*;

public class Floor {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter size: ");
		int n=scan.nextInt(),i,j,sum=0;
		int[] arr=new int[n];
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		for(i=0;i<n;i++) {
			for(j=0;j<n;j++) {
				sum+=Math.floorDiv(arr[i],arr[j]);
			}
		}
		System.out.println(sum);
		scan.close();
	}
}

/*
 * to print the spril matrix
 */
package com.HandsOnappln;
import java.util.*;
public class Spiral {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int t=scan.nextInt();
		while(t-->0) {
			int n=scan.nextInt();
	        
	        int arr[][]=new int[n][n];
	        
	        int i,j,a=0;
	        for(i=0;i<n;i++){
	            for(j=0;j<n;j++){
	                arr[i][j]=scan.nextInt();
	            }
	        }
	        int z;
	        if(n%2==0) {
	        	z=n/2;
	        }
	        else {
	        	z=(n/2)+1;
	        }
	        while(a<=z) { 
	        	
	        for(i=a;i<n-a;i++){
	            for(j=a;j<n-a;j++){
	                if((i==a)||((j==n-1-a)&&(i!=a))){
	                    System.out.print(arr[i][j] + " ");
	                }
	            }
	        }
	        for(i=n-1-a;i>=a;i--){
	            for(j=n-1-a;j>=a;j--){
	                if(((i==n-1-a)&&(j!=n-1-a))){
	                    System.out.print(arr[i][j] + " ");
	                }
	            }
	        }
	        for(i=n-1-a;i>=a;i--){
	            for(j=n-1-a;j>=a;j--){
	                if(((j==a)&&(i!=a)&&(i!=n-1-a))){
	                    System.out.print(arr[i][j]+ " ");
	                }
	            }
	        }
	        a++;
	        }
	        System.out.println();
		}
		scan.close();
	}
}

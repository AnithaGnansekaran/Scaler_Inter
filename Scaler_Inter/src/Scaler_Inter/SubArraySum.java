package Scaler_Inter;

import java.util.*;

public class SubArraySum{
	public static void main(String args[]){
		int[] A = {-4,1,3,2};
		// Sum of all the Subarrays
		int totalsum = 0;
		
		for(int s=0; s<A.length; s++) {
			int sum=0;
			for(int e=s; e<A.length; e++) {
				sum = sum + A[e];
				totalsum = totalsum + sum;
			}
			
		}
		System.out.println(totalsum);
	}
}
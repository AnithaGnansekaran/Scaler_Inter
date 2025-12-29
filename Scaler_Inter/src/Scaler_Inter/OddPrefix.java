package Scaler_Inter;

import java.util.*;

public class OddPrefix{
	public static void main(String args[]) {
		
		int A[] = {2,3,1,6,4,5};
		
		int Q[][] = {{1,3},{2,5},{0,4},{2,2}};
		
		int N = A.length;
		
		//Populating the prefix array
		int[] pf = new int[6];
		pf[0] = 0;
		for(int i=1; i<N; i++) {
			if(i%2==0) {
				pf[i] = pf[i-1];
			}
			else {
				pf[i] = pf[i-1] + A[i];
			}
		}
		
		//Answering the queries
		for(int i=0; i<Q.length; i++) {
			int L = Q[i][0];
			int R = Q[i][1];
			int sum = 0;
			if(L==0) {
				sum = pf[R];
			}
			else {
				sum = pf[R] - pf[L-1]; 
			}
			System.out.println(sum);
		}
		
		// Time complexity O(N+Q)
		// Space complexity O(N)
		
	}
}
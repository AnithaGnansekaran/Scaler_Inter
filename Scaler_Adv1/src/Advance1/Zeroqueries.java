package Advance1;

public class Zeroqueries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] A = {0, 0, 0, 0, 0, 0};
		int N = A.length;
		int[][] Q = {{3,4}, {1,3} , {4,-2}};
		int[] pf = new int[N];
		
		for(int i=0; i<Q.length; i++) {
			int idx = Q[i][0];
			int val = Q[i][1];
			
			A[idx] += val;
		}
		
		for(int i=1; i<N; i++) {
			A[i] += A[i-1];
		}
		
		for(int n: A) {
			System.out.print(n + " ");
		}
		

	}

}



package Advance1;

public class zero_multiple_queries {

		    public static void main(String[] args) {
		        int N = 7; // array size
		        int[] A = new int[N]; // initially all 0

		        // queries: {L, R, value}
		        int[][] Q = {
		            {1, 3, 2},
		            {3, 6, -1},
		            {2, 3, 3},
		            {0, 1, 4}
		        };

		        // Step 1: Apply difference array method
		        for (int i = 0; i < Q.length; i++) {
		            int L = Q[i][0];
		            int R = Q[i][1];
		            int val = Q[i][2];

		            A[L] += val;
		            if (R + 1 < N) {
		                A[R + 1] -= val;
		            }
		        }

		        // Step 2: Prefix sum to build final array
		        for (int i = 1; i < N; i++) {
		            A[i] += A[i - 1];
		        }

		        // Print result
		        for (int n : A) {
		            System.out.print(n + " ");
		        }
		    }
		
		
	}



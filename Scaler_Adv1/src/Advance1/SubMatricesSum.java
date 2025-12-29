package Advance1;

public class SubMatricesSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int[][] A = {
		            {-5, -2, 1, 13},
		            {-1, 0, 3, 14},
		            {0, 2, 6, 18}
		 			};
		 
		int ans = 0;
		int N = A.length, M = A[0].length;
		int contri = 0;
		
		for(int i=0; i<N; i++) {
			for(int j=0; j<M; j++) {
				contri = (i+1)*(j+1)*(N-i)*(M-j);
				ans += A[i][j]*contri;
			}	
		}
		
		System.out.println(ans);
	}

}

package Advance1;

public class Spiral_matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[][] A = {
		            {1, 2, 3, 4, 5},
		            {16, 17, 18, 19, 6},
		            {15, 24, 25, 20, 7},
		            {14, 23, 22, 21, 8},
		            {13, 12, 11, 10, 9}};

		int N = A.length;
		int i=0, j=0;
		while(N>1) {
			for(int cnt=1; cnt<N; cnt++) {
				System.out.println(A[i][j]);
				j++;
			}
			
			for(int cnt=1; cnt<N; cnt++) {
				System.out.println(A[i][j]);
				i++;
			}

			for(int cnt=1; cnt<N; cnt++) {
				System.out.println(A[i][j]);
				j--;
			}
			
			for(int cnt=1; cnt<N; cnt++) {
				System.out.println(A[i][j]);
				i--;
			}
			i++;
			j++;
			N=N-2;
		}
		
		if(N==1) {
			System.out.println(A[i][j]);
		}
		
	}

}

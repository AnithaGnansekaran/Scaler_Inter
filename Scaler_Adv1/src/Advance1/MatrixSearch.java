package Advance1;

public class MatrixSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int[][] Q = {
		            {-5, -2, 1, 13},
		            {-1, 0, 3, 14},
		            {0, 2, 6, 18}
		 			};
		
		 int N = Q.length, k=-1;
		 int M = Q[0].length;
		 int i=0, j = M-1;
		 boolean flag = false;
		 
		 
		 while(i<N && j>=0) {
			 if(Q[i][j] == k) {
				 flag = true;
			 }
			 if(Q[i][j]>k) {
				 j--;
			 }
			 else {
				 i++;
			 }
		 }
		 
		 System.out.println(flag);
	}
}

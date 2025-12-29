package Scaler_Inter;

import java.util.Arrays;

public class AntiDiagonal {
	public static void main(String args[]) {
		int[][] A = {
	     	    {1, 2, 3},
	     	    {4, 5, 6},
	     	    {7, 8, 9}
	     	};
		 int r=0, c=A.length-1;
		 int[] ans = new int[A.length];
		 
	     while(r<=A.length-1 && c>=0){
	    	 System.out.println(r + " " + c);
	         ans[r] = A[r][c];
	         System.out.println(ans[r]);
	         
	         r++;
	         c--;
	     }
	     
	     System.out.println(Arrays.toString(ans));
	
	}
	
}

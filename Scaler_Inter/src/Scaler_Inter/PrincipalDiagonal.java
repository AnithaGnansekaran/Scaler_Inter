package Scaler_Inter;

public class PrincipalDiagonal {
	    
	public static void main(String args[]) {
	        int sum = 0;
	        int[][] A = {
	        	    {1, 2, 3},
	        	    {4, 5, 6},
	        	    {7, 8, 9}
	        	};
	        
	        for(int row=0; row<A.length; row++){
	          sum += A[row][row];
	        }
	        System.out.println(sum);
	}

}

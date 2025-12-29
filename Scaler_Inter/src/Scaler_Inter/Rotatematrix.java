package Scaler_Inter;
import java.util.*;


public class Rotatematrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
	     matrix.add(new ArrayList<>(Arrays.asList(1, 2, 3)));
	     matrix.add(new ArrayList<>(Arrays.asList(4, 5, 6)));
	     matrix.add(new ArrayList<>(Arrays.asList(7, 8, 9)));

	     int N = matrix.size();
	     for(int col=0; col<N; col++) {
	    	 for(int row=col+1; row<N; row++) {
	    		 int temp = matrix.get(row).get(col);
	    		 matrix.get(row).set(col, matrix.get(col).get(row));
	    		 matrix.get(col).set(row, temp);
	    	 }
	     }
	     
	     System.out.println(matrix);
	     for(int i=0; i<N; i++) {
	    	 Collections.reverse(matrix.get(i));
	     }
	
	     System.out.println(matrix);
	}
	

}

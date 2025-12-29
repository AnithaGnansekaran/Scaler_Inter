package Scaler_Inter;

import java.util.ArrayList;
import java.util.Arrays;

public class Transpose {
	
	public static ArrayList<ArrayList<Integer>> solve(ArrayList<ArrayList<Integer>> A) {
        int row_size = A.size();
        int col_size = A.get(0).size();
        
        ArrayList<ArrayList<Integer>> result = new ArrayList<ArrayList<Integer>>();
        
        for(int col=0; col<col_size; col++){
        	ArrayList<Integer> newrow = new ArrayList<Integer>();
        	for(int row=0; row<row_size; row++){
            	newrow.add(A.get(row).get(col));
            }
        	result.add(newrow);
        }
		System.out.println(result);
		return result;	
    }
	public static void main(String args[]) {
			ArrayList<ArrayList<Integer>> arr = new ArrayList<ArrayList<Integer>>();
			ArrayList<Integer> a1 = new ArrayList<Integer>(Arrays.asList(1,2));
			ArrayList<Integer> a2 = new ArrayList<Integer>(Arrays.asList(3,4));
			ArrayList<Integer> a3 = new ArrayList<Integer>(Arrays.asList(5,6));
			
			arr.add(a1);
			arr.add(a2);
			arr.add(a3);
			
			solve(arr);
	
	}

}

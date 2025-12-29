package Scaler_Inter;

import java.util.*;


public class CostOfDeletion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> arr = new ArrayList<Integer>(Arrays.asList(2,1,4));
		
		Collections.sort(arr);		
		Collections.reverse(arr);
		System.out.println(arr);
		int cost = 0;
		for(int i=0; i<arr.size(); i++) {
			cost = cost + (arr.get(i)*(i+1));
		}
		System.out.println(cost);
		
	}

}

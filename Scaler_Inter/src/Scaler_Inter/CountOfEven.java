package Scaler_Inter;

import java.util.*;

public class CountOfEven{
	public static void main(String args[]) {
		ArrayList<Integer> arr = new ArrayList<Integer>();
		arr.add(2);
		arr.add(7);
		arr.add(9);
		arr.add(3);
		arr.add(6);
		arr.add(8);
		arr.add(5);
		
		//build a prefix array
		ArrayList<Integer> pfarr = new ArrayList<Integer>();
		if(arr.get(0)%2==0) {
			pfarr.add(1);
		}
		else {
			pfarr.add(0);
		}
		
		for(int idx=1; idx<arr.size(); idx++) {
			if(arr.get(idx)%2==0) {
				pfarr.add(pfarr.get(idx-1)+1);
			}
			else {
				pfarr.add(pfarr.get(idx-1));
			}
		}
		
		System.out.println(pfarr);
		
		//Q array
		ArrayList<ArrayList<Integer>> Q = new ArrayList<ArrayList<Integer>>();
		Q.add(new ArrayList<>()); // row 0
        Q.add(new ArrayList<>()); // row 1
        Q.add(new ArrayList<>()); // row 2
		
		Q.get(0).add(3);
		Q.get(0).add(6);
		Q.get(1).add(1);
		Q.get(1).add(2);
		Q.get(2).add(0);
		Q.get(2).add(5);
		
	
		for(int idx=0;idx<Q.size();idx++) {
			int L = Q.get(idx).get(0);
			int R = Q.get(idx).get(1);
			int sum = 0;
			if(L==0) {
				sum = pfarr.get(R);
			}
			else {
				sum = pfarr.get(R) - pfarr.get(L-1);
			}
			
			System.out.println("Query " + idx + " = " + sum );
			
		}
		
	
		
	}
}


package Scaler_Inter;

import java.util.*;

public class ContributionOfithelement{
	public static void main(String args[]) {
		int[] A = {-4,1,3,2};
		
		int totalsum=0;
		int N = A.length;
		for(int i=0; i<N; i++) {
			int contri = A[i]*((i+1)*(N-i));
			totalsum = totalsum+contri;
		}
		System.out.println(totalsum);
	}
}
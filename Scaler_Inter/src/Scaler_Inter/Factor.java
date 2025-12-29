package Scaler_Inter;
import java.util.*;

public class Factor{
	public static int countOfFactors(int N) {
		int count = 0;
		for(int i=1; i<=N; i++) {
			if(N%i == 0) {
				count++;
			}
		}
		System.out.println(count);
		return count;
	}
	
	public static int optimizedCntOfFactors(int N) {
		int count = 0;
		for(int i=1; i<=Math.sqrt(N); i++) {
			if(N%i == 0) {
				if(N/i==i) {
					count++;
				}
				else {
				count+=2;
				}
			}
		}
		System.out.println(count);
		return count;
	}
	
	public static boolean checkPrime(int N) {
		if(optimizedCntOfFactors(N)==2) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static void main(String args[]) {
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		countOfFactors(n);
		optimizedCntOfFactors(n);
		System.out.println(checkPrime(n));
		
	}
}
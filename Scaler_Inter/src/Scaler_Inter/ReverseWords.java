package Scaler_Inter;

import java.util.Collections;

public class ReverseWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String str = "I am awesome";
//		String[] words = str.split("\\s+");
//		
//		StringBuilder reverse = new StringBuilder();
//		
//		for(int i=words.length-1; i>=0; i--) {
//			reverse.append(words[i]);
//			if(i!=0) {
//				reverse.append(" ");
//			}
//		}
//		
//		System.out.println(reverse.toString());
//		
		
		String A = "abcdef";
		String rev = "";
		for(int i=A.length()-1; i>=0; i--) {
			rev += A.charAt(i);
		}
		
		System.out.println(rev);
	}

}

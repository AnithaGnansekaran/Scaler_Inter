package Advance1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Merge {

    public static void main(String[] args) {
        int[][] A = {{1,10}, {2,3}, {4,5}, {9,12}, {17,20}};
        int N = A.length;

        // Sort intervals by start time
        Arrays.sort(A, Comparator.comparingInt(o -> o[0]));

        int prevS = A[0][0];
        int prevE = A[0][1];
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        for (int i = 1; i < N; i++) {
            if (A[i][0] <= prevE) {
                // Overlapping interval → merge
                prevS = Math.min(prevS, A[i][0]);
                prevE = Math.max(prevE, A[i][1]);
            } else {
                // No overlap → store previous interval
                ArrayList<Integer> temp = new ArrayList<>();
                temp.add(prevS);
                temp.add(prevE);
                arr.add(temp);

                // Reset to current interval
                prevS = A[i][0];
                prevE = A[i][1];
            }
        }

        // Add the last interval
        ArrayList<Integer> temp = new ArrayList<>();
        temp.add(prevS);
        temp.add(prevE);
        arr.add(temp);

        // Print result
        System.out.println(arr);
    }
}

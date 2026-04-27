/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.st10538230.ice_task5;

/**
 *
 * @author Admin
 */
import java.util.Arrays;

public class ICE_Task5 {

    public static void main(String[] args) {
       // Parallel arrays: names and scores
        String[] names = {"Thendo", "Beauty", "Khorommbi", "David", "Wanga"};
        int[] scores = {85, 92, 76, 90, 88};

        // Sort both arrays together by scores (simple bubble sort)
        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - i - 1; j++) {
                if (scores[j] > scores[j + 1]) {
                    // Swap scores
                    int tempScore = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = tempScore;

                    // Swap corresponding names
                    String tempName = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = tempName;
                }
            }
        }

        // Display sorted results
        System.out.println("Sorted Students by Score:");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + " - " + scores[i]);
    }
}
}

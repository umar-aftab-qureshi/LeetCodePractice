package io.github.umar.leetCodeProblems;

import java.util.HashMap;
import java.util.Map;

public class TwoSumProblem {

    //bruteForce solution

    public static int[] getResultOfTwoSumProblemBruteForce(int[] array, int targetNumber) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                System.out.printf("--> i = %d and j = %d --> Sum = %d and target is %d\n", i, j, i + j, targetNumber);
                if (array[i] + array[j] == targetNumber) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    // optimized approach

    public static int[] getTwoSumResult(int[] array, int targetNumber) {
        Map<Integer, Integer> visitedValues = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            int complement = targetNumber - array[i];
            if (visitedValues.containsKey(complement)) {
                return new int[]{visitedValues.get(complement), i};
            }
            visitedValues.put(array[i], i);
        }
        return new int[]{};
    }
}

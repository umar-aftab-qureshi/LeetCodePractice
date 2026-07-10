package io.github.umar.leetCodeProblems;

public class TwoSumProblem {

    //bruteForce solution

    public static int[] getResultOfTwoSumProblemBruteForce(int[] array,int targetNumber) {
        for (int i=0;i<array.length;i++) {
            for(int j=i+1;j<array.length;j++) {
                System.out.printf("--> i = %d and j = %d --> Sum = %d and target is %d\n",i,j,i+j,targetNumber);
                if (array[i] + array[j] == targetNumber) {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
}

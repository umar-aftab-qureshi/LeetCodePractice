package io.github.umar;

import io.github.umar.leetCodeProblems.TwoSumProblem;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] response = TwoSumProblem.getResultOfTwoSumProblemBruteForce(new int[]{1, 2, 4, 6, 7, 8, 4, 3}, 4);
//        int[] response = TwoSumProblem.getTwoSumResult(new int[]{1, 2, 4, 6, 7, 8, 4, 3}, 4);
        System.out.println(Arrays.toString(response));
    }
}

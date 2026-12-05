package DP;

//Problem : you can climb stairs in 2 ways , 1 at a time and 2 at a time
//          return all possible unique time you can climb n number of stairs

import java.util.Arrays;

public class ClimbStairs {

    //1.Top down memorization
    public static int climbStairsRecursion(int n){
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return cs(n,memo);
    }
    private static int cs(int n, int[] memo){
        if (n <= 2){
            return n;
        }
        if(memo[n] != -1){
            return memo[n];
        }
        memo[n] = cs(n - 1, memo) + cs(n - 2, memo);
        return memo[n];
    }

    //2. Bottom up
    public static int climbStairs(int n){
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);

        memo[1] = 1;
        memo[2] = 2;

        for (int i = 3; i <= n; i++){
            memo[i] = memo[i - 1] + memo[i - 2];
        }
        return memo[n];
    }


    public static void main(String[] args){

    }
}

package DP;

//Problem : you can climb stairs in 2 ways , 1 at a time and 2 at a time
//          return all possible unique time you can climb n number of stairs

import java.util.Arrays;

public class ClimbStairs {

    //1.Top down memorization
    public static int climbStairsRecursion(int n){
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return helper(n,memo);
    }
    private static int helper(int n, int[] memo){
        if (n <= 2){
            return n;
        }
        if(memo[n] != -1){
            return memo[n];
        }
        memo[n] = helper(n - 1, memo) + helper(n - 2, memo);
        return memo[n];
    }

    //2. Bottom up
    public static int climbStairs(int n){
        if (n <= 2){
            return n;
        }

        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n; i++){
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    //3. Bottom up space optimization
    public static int climbStairsSpace(int n){
        if (n <= 2){
            return n;
        }
        int prev1 = 2;
        int prev2 = 1;

        for(int i = 3; i <= n; i++){
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    public static void main(String[] args){

        System.out.println(climbStairs(4));
        System.out.println(climbStairs(5));
        System.out.println(climbStairsSpace(6));
        System.out.println(climbStairsRecursion(6));
    }
}

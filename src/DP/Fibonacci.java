package DP;

import java.util.Arrays;

public class Fibonacci {

    //Top Down memorization
    public int fibonacci(int n){
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return fib(n, memo);
    }
    private int fib(int n, int[] memo){
        if(n <= 1){
            return n;
        }
        if (memo[n] != -1){
            return memo[n];
        }

         memo[n] = fib(n - 2, memo) + fib(n - 1, memo);
        return memo[n];
    }

    //Bottom Up
    public int fib(int n){
        if (n <= 1){
            return n;
        }
        int[] memo = new int[n + 1];
        memo[0] = 0;
        memo[1] = 1;

        for (int i = 2; i <= n; i++){
            memo[i] = memo[i - 1] + memo[i - 2];
        }
        return memo[n];
    }
    //Bottom up space optimization
    public int fibSpace(int n){
        if(n <= 1){
            return n;
        }
        int prev1 = 0;
        int prev2 = 1;

        for (int i = 2; i <= n; i++){
            int curr = prev1 + prev2;
            prev1 = prev2;
            prev2 = curr;
        }
        return  prev2;
    }

    public static void main(String[] args){
        Fibonacci f = new Fibonacci();
        int res = f.fibonacci(6);
        int res2 = f.fib(6);
        System.out.println(res);
        System.out.println(res2);
    }
}

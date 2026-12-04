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

    public static void main(String[] args){
        Fibonacci f = new Fibonacci();
        int res = f.fibonacci(6);
        System.out.println(res);
    }
}

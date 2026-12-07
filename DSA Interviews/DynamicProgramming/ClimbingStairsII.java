package DynamicProgramming;        ///  via Memoization

import java.util.Arrays;

public class ClimbingStairsII {
    public static int climbStairs(int n, int[] dp) {

        if (n == 1 || n == 2) {          // Base cases or use    if (n==0 || n==1) return 1;
            return n;
        }
        if(dp[n] != -1){
            return dp[n];
        }
        dp[n] = climbStairs(n-1,dp) + climbStairs(n-2,dp);

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 5;
        int[] dp = new int [n+1];
        Arrays.fill(dp,-1);

        int result = climbStairs(n,dp);
        System.out.println("Number of ways: " + result);
    }
}
package DynamicProgramming;           ///  via  Tabulation (starting with our smallest ans 0,1 and build  towards the final ans)


public class FibonacciDP2 {

    public static int findFibonacci (int n) {

        int[] dp = new int [n+1];

        // Base Cases:
        dp[0] = 0;
        dp[1] = 1;

        for(int i = 2; i <= n; i++){          // i <= n ;  Because we need to calculate Fibonacci values all the way up to n
            dp[i] = dp[i-1] + dp [i-2];
        }
        return dp[n];
    }

    public static void main(String[] args) {

        int n = 5;
        System.out.println(findFibonacci(n));
    }
}
/*

Complexity
- Time Complexity: O(n) — the loop runs n−1 times.
- Auxiliary Space: O(n) — we use an array of size n+1.


 */
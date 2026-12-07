package DynamicProgramming;       ///  via Memoization

import java.util.Arrays;

public class FibonacciI {

    public static int findFibonacci (int n, int[] f) {

        if (n <= 1) return n;      // For 0 and 1, Fibonacci is the same value.  Fib(0) = 0 and Fib(1) = 1.

        if (f[n] != -1) {          //  Check if the answer is already calculated
            return f[n];
        }

        f[n] = findFibonacci(n-1, f) + findFibonacci(n-2,f);     ///  Calculate and store the answer

        return f[n];
    }

    public static void main (String[]args){
        int n = 6;
        int[] f = new int[n + 1];     // n+1 because we need indices from 0 to 6. That makes it a total of 7 elements. (6+1)

        Arrays.fill(f,-1);     //  Initialize every position with -1.

        System.out.println(findFibonacci(n, f));
    }
}
/**

 Index:  0   1   2   3   4   5   6
 Value: -1  -1  -1  -1  -1  -1  -1
 We initialize everything to -1 to indicate that no Fibonacci result has been calculated yet.


 If the value is not -1, we already calculated it.
 Instead of calculating it again, we simply return the stored result.


 f[n] = findFibonacci(n - 1, f) + findFibonacci(n - 2, f);
 Notice that we pass the same f array to both recursive calls. This allows all recursive calls to share the same DP array.



 Approach	Time	  Auxiliary    Space
 Normal Recursion	   O(2ⁿ)   	   O(n)
 DP (Memoization)	   O(n)	       O(n)

 The DP solution takes O(n) time because each Fibonacci value is calculated only once.


 Recursion breaks a problem into smaller subproblems.
 Memoization stores the results of those subproblems.
 When the same subproblem appears again, we reuse its stored result.

 */
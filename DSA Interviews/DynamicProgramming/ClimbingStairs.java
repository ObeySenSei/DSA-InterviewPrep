package DynamicProgramming;       /// Recursion
///
public class ClimbingStairs {

    public static int climbStairs(int n) {

        if (n == 1 || n == 2) {          // Base cases or use    if (n==0 || n==1) return 1;
            return n;
        }

        return climbStairs(n - 1) + climbStairs(n - 2);     // Explore both possible choices
    }

    public static void main(String[] args) {

        int n = 5;

        int result = climbStairs(n);
        System.out.println("Number of ways: " + result);
    }
}

package DynamicProgramming;

public class FibonacciRecursion {

    public static int findFibonacci (int n){
        if (n <= 1) return n;             // For 0 and 1, Fibonacci is the same value.  Fib(0) = 0 and Fib(1) = 1.

        return findFibonacci(n-1) + findFibonacci(n-2);
    }
    public static void main(String[] args) {
        int n = 6;
        System.out.println(findFibonacci(n));
    }
}
/**

 The Fibonacci sequence: 0, 1, 1, 2, 3, 5, 8
 */
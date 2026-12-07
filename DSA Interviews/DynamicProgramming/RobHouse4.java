package DynamicProgramming;

public class RobHouse4 {

    public static int rob(int[] arr){
        int n = arr.length;

        if (n == 0) return 0;      // empty-array check
        if (n==1) return arr[0];   // if there is only one house, the maximum money we can rob is simply the money in that house.

        int prev2 = 0;          // prev2 = 2 houses back (Initially has value 0)
        int prev1 = arr[0];     // select index arr[0] = 2

        for(int i=1; i<n; i++){

            int pick = prev2 + arr[i];        // 0 + 7   arr[1]

            int notPick = prev1;

            int current = Math.max(pick,notPick);    // max(7,2)   Current only contains the maximum money we can rob up to the current house.

            prev2 = prev1;          // 0 becomes 2
            prev1 = current;        // becomes 7     After every iteration, prev2 and prev1 move forward to store the two latest DP answers.

        }
        return prev1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 9, 3, 1};
        System.out.println(rob(arr));
    }
}
/**
 *
 when our loop will reach n-1, prev1 represents the maximum money from house 0 through house 4 — the entire array.
 prev1 holds the final answer because it is updated with the optimal solution at every iteration,
 and the last iteration processes the final house.
 Thus, after the loop, prev1 contains the optimal solution for the entire array.  Dryran in Copy

 */
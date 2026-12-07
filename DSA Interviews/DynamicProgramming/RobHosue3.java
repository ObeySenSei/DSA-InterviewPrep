package DynamicProgramming;     // via Tabulation

public class RobHosue3 {

    public static int rob(int[] nums){

        int n = nums.length;
        int[] dp = new int[n];

        dp[0] = nums[0];  //  Initially in our DP array, index 0 stores the maximum money we can rob considering only the first house 2.

        for(int i=1; i<n; i++){      // i = 1 because we have already calculated the answer for index 0.
            int pick = nums[i];      // Selects nums[1] - House 7

            if(i > 1){               ///  We use if (i > 1) because we can only access dp[i - 2] when i is greater than 1. This ensures that dp[i - 2] is accessed only when a valid index exists.
                pick = pick + dp[i-2];
            }

            int notPick = dp[i-1];    // selects dp[2-1] that is 7

            dp[i] = Math.max(pick,notPick);
        }

        return dp[n-1];              // By the time the loop finishes, dp[n-1] contains the maximum money we can rob considering all houses.
    }
    public static void main(String[] args) {
        int[] nums = {2, 7, 9, 3, 1};

        System.out.println(rob(nums));
    }
}

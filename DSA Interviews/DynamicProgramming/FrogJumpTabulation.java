package DynamicProgramming;

public class FrogJumpTabulation {
    public static int minCost(int[] height){
        int n = height.length;
        if(n==1) return 0;               // If there is only 1 stair say 30, then the minCost to reach 30 is 0.

        int[] dp = new int[n];

        dp[0] = 0;                                  // minCost to reach the 0th Index is 0;
        dp[1] = Math.abs(height[1] - height[0]);    // minCost to reach the 1st Index is the absolute difference between height[1] and height[0]

        for(int i=2; i<n; i++){

            int jump1 = dp[i-1] + Math.abs(height[i] - height[i-1]);   // height[i] - i th Index (could be the last stair) and height[i-1] is the total minCost to reach upto i stairs.
            int jump2 = dp[i-2] + Math.abs(height[i] - height[i-2]);

            // Min cost of both the Cases
            dp[i] = Math.min(jump1, jump2);
        }
        return dp[n-1];
    }
    public static void main(String[] args) {

        int[] height = {30, 20, 50, 10, 40};
        System.out.println(minCost(height));
    }
}

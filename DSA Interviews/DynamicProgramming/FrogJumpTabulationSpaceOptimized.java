package DynamicProgramming;

public class FrogJumpTabulationSpaceOptimized {

    public static int minCost(int[] height){
        int n = height.length;
        if(n==1) return 0;               // If there is only 1 stair say 30, then the minCost to reach 30 is 0.

        int prev2 = 0;                                 // dp[0]
        int prev = Math.abs(height[1] - height[0]);   // dp[1]

        for(int i=2; i<n; i++){

            int jump1 = prev + Math.abs(height[i] - height[i-1]);   // height[i] - i th Index (could be the last stair) and height[i-1] is the total minCost to reach upto i stairs.
            int jump2 = prev2 + Math.abs(height[i] - height[i-2]);

            /// Min cost of both the Cases
            int current = Math.min(jump1, jump2);

            prev2 = prev;
            prev = current;
        }
        return prev;                         /// The previous current state becomes the new previous state.
    }
    public static void main(String[] args) {

        int[] height = {30, 20, 50, 10, 40};
        System.out.println(minCost(height));
    }
}

/**

 What should you understand about these two lines?
 prev2 = prev;
 prev = curr;


 Think of it as shifting the DP states forward.

 Before updating:
 Variable	Value	 Represents
 prev2	       0	  dp[i-2]
 prev	      10	  dp[i-1]
 curr	      20	   dp[i]

 After updating:
 Variable	   Value	Represents
 prev2	        10	     dp[i-1]
 prev	        20	      dp[i]

 Why? Because in the next iteration, the previous current state becomes the new previous state.


 Tabulation means solving the DP problem from the base case toward the final answer using a loop.
 Absolute difference means the positive difference between two numbers, regardless of which number is bigger.
 */

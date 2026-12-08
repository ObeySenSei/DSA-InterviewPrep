package DynamicProgramming;


public class Test {
    public static int rob(int[] nums){
        int n = nums.length;
        if(n==1) return nums[0];

        int case1 = helper(nums,0, n-2);
        int case2 = helper(nums,1, n-1);

        return Math.max(case1,case2);
    }

    public static int helper(int[]nums, int start, int end){

        int n = end - start + 1;          // +1 to accumulate for array indexing
        int[] dp = new int[n];            // This will be the size of the dp array for both cases

        dp[0] = nums[start];

        if(n==1) return dp[0];

        dp[1] = Math.max(nums[start] , nums[start+1]);

        for(int i=2; i<n; i++){
            dp[i] = Math.max (dp[i-1], dp[i-2] + nums[start + i]);
        }
        return dp[n-1];

    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 9, 3, 1};

        System.out.println(rob(nums));
    }
}
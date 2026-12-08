package DynamicProgramming;

public class RobHouseIIB {
    public static int rob(int[] nums){
        int n = nums.length;
        if(n==1) return nums[0];
        if(n==2) return Math.max(nums[0],nums[1]);

        int case1 = helper(nums,0,n-2);
        int case2 = helper(nums,1,n-1);

        return Math.max(case1,case2);
    }
    public static int helper (int[] nums, int start, int end){

       int prev2 = nums[start];                             // Two houses previous        2
       int prev = Math.max(nums[start], nums[start+1]);     //                     (2,7)  7

       for(int i = start+2; i<=end; i++){

           int current = Math.max(prev, prev2 + nums[i]);   //   (7, 2+9)  ->  gives us 11

           prev2 = prev;                                // next start will become prev2, 2 becomes 7
           prev = current;                              // prev = 11;    Keep updating prev with the latest result.
       }

       return prev;                       //  Return the maximum money that can be robbed.
    }
    public static void main(String[] args) {
        int[] nums = {2, 7, 9, 3, 1};
        System.out.println(rob(nums));
    }
}

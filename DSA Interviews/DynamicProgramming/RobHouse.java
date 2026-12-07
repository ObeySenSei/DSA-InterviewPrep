package DynamicProgramming;

public class RobHouse {

    public static int rob(int[] nums, int i){

        /// Base cases
        if (i < 0) return 0;           // There are no houses left to rob
        if (i==0) return nums[0];      // We only have the first house remaining

        int pick = nums[i] + rob(nums, i - 2);       // Choice 1: Pick the current house
        int notPick = rob(nums,i - 1);               // Choice 2: Do not pick the current house

        return Math.max(pick,notPick);

    }
    public static void main(String[] args) {
        int[] nums = {2, 7, 9, 3, 1};
        int n = nums.length;

        System.out.println(rob(nums,n-1));       // n-1 because we start from the last index 1. Array indexing starts at 0, so the last house is at index n - 1.
    }
}

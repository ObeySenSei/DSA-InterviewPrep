package DynamicProgramming;     ///  via Tabulation

public class RobHouseIIA {

    public static int rob(int[] nums) {

        int n = nums.length; if (nums.length == 1) return nums[0];  if (nums.length == 2) return Math.max(nums[0],nums[1]);

        int case1 = robLinear(nums, 0, n - 2);    // Case 1: Exclude the last house
        int case2 = robLinear(nums, 1, n - 1);    // Case 2: Exclude the first house

        return Math.max(case1, case2);
    }

    public static int robLinear(int[] nums, int start, int end) {

        int n = end - start + 1;      // calculating how many houses are included in the current case.        (3 - 0) + 1 = 4 elements

        int[] dp = new int[n];
        dp[0] = nums[start];          // It means: The maximum money we can rob from the first house of our selected range is the money in that house itself.

        if (n == 1) {
            return dp[0];             // if there is only one house in our selected range, the maximum money we can rob is simply the money in that house.
        }                             // Look at the next line in our code: If n == 1, our DP array has only one element: There is no dp[1]. Trying to access it would cause:ArrayIndexOutOfBoundsException. Therefore, we return early.

        dp[1] = Math.max(nums[start], nums[start + 1]);      // Initially, I handle the first two houses separately. Since adjacent houses cannot both be robbed, I take the maximum of their individual values and store it in dp[1].

        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[start + i]);  // The reason we write nums[start + i] instead of simply nums[i] is that our DP array starts from index 0, but our selected range in the original array might start from index 1.
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 9, 3, 1};

        System.out.println(rob(nums));
    }
}

/**

 This DP array has its own indices:
 dp index:       0    1    2    3
 nums index:     1    2    3    4
 nums value:     7    9    3    1

 Notice the difference?
 - dp[0] corresponds to nums[1].
 - dp[1] corresponds to nums[2].
 - dp[2] corresponds to nums[3].
 - dp[3] corresponds to nums[4].

 dp[i]	            Position i in our new DP array
 nums[i]	        Position i in the original array
 nums[start + i]	Position corresponding to i in our selected range

 We use nums[start + i] because the DP array uses zero-based indexing relative to the selected range,
 whereas the original array retains its original indices. Adding start maps the DP index to the correct original array index.



 We are calculating the number of elements in an inclusive index range. Since both the starting and ending indices are included,
 the total number of SELECTED elements is : end - start + 1.

 Remember:
 - dp[0] = Maximum money we can rob from the first house.
 - dp[1] = Maximum money we can rob from the first TWO houses.
 We cannot rob both houses because they are adjacent.

 Therefore, we have two choices:
 1. Rob the first house.
 2. Rob the second house.

      Code	                                                                  Meaning
 dp[0] = nums[start]	                                    Maximum money from the first house
 dp[1] = Math.max(nums[start], nums[start+1])	            Maximum money from the first two houses
 dp[i] = Math.max(dp[i-1], dp[i-2] + nums[start+i])         Maximum money considering houses up to position i


 dp[i] represents:
 The maximum money we can rob from the selected range, starting at start and ending at position i (relative to that range).
 Choice 1: Skip the current house:  dp[i-1]
 Choice 2: Rob the current house:  dp[i-2] + nums[start+i]

 If we rob the current house:
 - We add its money.
 - We cannot rob the immediately previous house.
 - Therefore, we add the maximum money collected up to two positions back.



 1. Since houses are arranged in a circle, the first and last houses are adjacent.
 2. Therefore, I divide the problem into two cases.
 3. In the first case, I exclude the last house.
 4. In the second case, I exclude the first house.
 5. For each case, I apply the House Robber I tabulation recurrence:  [dp[i]=max(dp[i-1],dp[i-2]+nums[start+i])]
 6. Finally, I return the maximum of both cases.


 */


import java.util.Arrays;
public class MergeSortedArray{
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;

        int[] nums2 = {2, 5, 6};
        int n = 3;

        int[] result = mergeArray(nums1,m,nums2,n);     ///  We are assigning the returned array reference to result. NOT creating a new array. Both variables point to the same array in memory.
        System.out.println(Arrays.toString(result));
    }
    public static int[] mergeArray(int[] nums1, int m, int[] nums2, int n) {

        // Initialize your 3 pointers
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        // Compare elements from the end
        while (i >= 0 && j >= 0) {

            if (nums1[i] >= nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {                     // This loop executes if nums1[i] <= nums2[j]. Basically, the Element from nums2 is copied
                nums1[k] = nums2[j];
                j--;
            }

            k--;                         // irrespective of whichever operation is performed, we have to decrement k.
        }

        while (j >= 0) {                 // If nums is exhausted that is  i = -1, Copy remaining elements of nums2  into nums1.
            nums1[k] = nums2[j];
            j--;
            k--;
        }
        return nums1;          // return the modified nums1 array.
    }
}

/**

 If nums2 has remaining elements, we copy them into the remaining positions of nums1 to complete the merge, in that exact order
 Because we know the remaining elements have already been sorted in a Non-decreasing order.


 To test other cases:
 nums1 = [4, 5, 6, 0, 0, 0]
 nums2 = [1, 2, 3]

 If both elements are equal, the else block executes and takes the element from nums2.
 This is perfectly valid because both arrays are sorted and equal elements can appear in either order.


 What to tell your interviewer about the Final loop

 After the main comparison loop terminates, one of the two arrays has been exhausted.
 If nums2 still contains unprocessed elements, I need to copy them into the remaining empty positions of nums1.
 However, if nums1 still contains elements, I do not need another loop because those elements are already in their correct sorted positions.

 This is why I only need a remaining-elements loop for nums2.


 A. Why do we traverse from right to left?
 Since nums1 already contains the first sorted array and has empty positions at the end,
 I use those empty positions to build the merged array in-place, starting from the last index.

 This is the most important insight.
 If you start from the beginning, you risk overwriting elements of nums1 that you have not processed yet.


 B. Why do we need three pointers?
 Pointer	                        Responsibility
 i = m - 1	                 Tracks the last valid element of nums1.
 j = n - 1	                 Tracks the last valid element of nums2.
 k = nums1.length - 1	     Tracks the position where the next largest element should be placed.


 C. Why do we use >= or >?

 if (nums1[i] >= nums2[j])
 If both elements are equal, the else block selects the element from nums2.

 You could also use: if (nums1[i] > nums2[j])
 The important thing is that we place the larger element at the back.


 D. Why don't we need another loop for nums1?
 Any remaining elements in nums1 are already in their correct positions because we are filling the array from right to left.
 We only need to copy the remaining elements of nums2.


 3. Complexity analysis
  Time: (O(m+n)) — Each element is processed at most once.
  Auxiliary Space: (O(1)) — We modify nums1 directly without creating another array.
 */
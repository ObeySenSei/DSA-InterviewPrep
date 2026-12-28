import java.util.Arrays;

public class MergeSortedArrayBruteForce {
    static void main() {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;

        int[] nums2 = {2,5,6};
        int n = 3;

        merge(nums1,m,nums2,n);
        System.out.println(Arrays.toString(nums1));

    }

    private static void merge(int[] nums1, int m, int[] nums2, int n) {

        int[] result = new int [m+n];
        int i=0, j=0, k=0;

        while(i<m && j<n){

            if(nums1[i] >= nums2[j]){
                result[k] = nums2[j];
                j++;
            } else {
                result[k] = nums1[i];
                i++;
            }
            k++;
        }
        while (i<m){                       // Copy remaining elements from nums1
            result[k] = nums1[i];
            i++;
            k++;
        }
        while (j<n){                       // Copy remaining elements from nums2
            result[k] = nums2[j];
            j++;
            k++;
        }

        // Copy merged result back into nums1

        for(int x=0; x<m+n; x++){
            nums1[x] = result[x];
        }
    }
}

/*

Whenever you insert an element into result, k must advance. Regardless of whether the element came from nums1 or nums2.
Time and Space Complexity in PDF.

The only downside of this approach is that we are creating an extra temporary array which uses 0(m+n) space , whereas in the
Q we are req to solve in O(1).
 */

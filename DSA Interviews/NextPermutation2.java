import java.util.Arrays;
public class NextPermutation2 {

    public static void main(String[] args) {
        int[]arr = {1, 3, 5, 4, 2};
        int[] result = findNextPermutation(arr);
        System.out.println(Arrays.toString(result));
    }

    private static int[] findNextPermutation(int[] arr) {

        int pivot = -1;
        int n = arr.length;

        for(int i = n-2; i>=0 ; i--){

            if(arr[i] < arr[i+1]){
                pivot = i;
                break;
            }
        }

        if(pivot == -1){
            reverse(arr,0,n-1);
            return arr;
        }

        for (int i=n-1; i>pivot; i--){
            if(arr[i] > arr[pivot]){
                swap(arr,pivot,i);              // Swap 3 with 4
                break;
            }
        }

        /// Reverse
        reverse(arr,pivot + 1,n-1);
        return arr;
    }

    private static void reverse(int[] arr, int left, int right) {

        while(left < right){
            swap(arr,left,right);
            left++;
            right--;
        }

    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

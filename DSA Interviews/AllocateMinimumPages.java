public class AllocateMinimumPages {      ///  Smallest possible "maximum pages per student"

    public static void main(String[] args) {
        int[] arr = {12, 34, 67, 90};
        int m = 2;

        int ans = allocatePages(arr, m);
        System.out.println("Minimum pages: " + ans);
    }

    public static int countStudents(int[] arr, int pages) {

        int students = 1;
        int pagesAllocated = 0;

        for (int i = 0; i < arr.length; i++) {

            if (pagesAllocated + arr[i] <= pages) {
                pagesAllocated += arr[i];

            } else {
                students++;
                pagesAllocated = arr[i];
            }
        }
        return students;
    }

    public static int allocatePages(int[] arr, int m) {

        int n = arr.length;

        // Students cannot be more than the no. of available books
        if (m > n) {
            return -1;
        }

        int low = 0;
        int high = 0;

        // Find minimum and maximum search boundaries
        for (int i = 0; i < n; i++) {

            low = Math.max(low, arr[i]);        // Will store the max value (book) in the Array.
            high += arr[i];                     // High value will keep on incrementing to the max available page value.
        }
        /**  arr = {12, 34, 67, 90}, n = 4
         *   low = 90   : A student assigned this book must read all 90 pages since books cannot be split.
         *   high = 203 : Total pages across all books. One student reading every book takes 203 pages.
         */

        // Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;
            int students = countStudents(arr, mid);

            if (students <= m) {
                high = mid - 1;    // Possible answer, try smaller maximum

            } else {
                low = mid + 1;     // Need more pages capacity  (if students > m)
            }
        }
        return low;
    }
}

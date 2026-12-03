public class AllocateMinimumPages {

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

        // If students are more than books
        if (m > n) {
            return -1;
        }

        int low = 0;
        int high = 0;

        // Find minimum and maximum search boundaries
        for (int i = 0; i < n; i++) {

            low = Math.max(low, arr[i]);
            high += arr[i];
        }

        // Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;
            int students = countStudents(arr, mid);

            if (students <= m) {
                // Possible answer, try smaller maximum
                high = mid - 1;

            } else {

                // Need more pages capacity
                low = mid + 1;
            }
        }
        return low;
    }


}

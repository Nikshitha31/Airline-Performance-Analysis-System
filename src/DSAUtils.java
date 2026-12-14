import java.util.ArrayList;
import java.util.Comparator;

// Our own sorting and searching algorithms
public class DSAUtils {

    // Merge sort: split the list in two halves, sort each, then merge them.
    // The Comparator tells us which of two items should come first.
    // Time complexity: O(n log n)
    public static <T> void mergeSort(ArrayList<T> list, Comparator<T> comparator) {
        if (list.size() <= 1) {
            return; // a list with 0 or 1 item is already sorted
        }

        int mid = list.size() / 2;
        ArrayList<T> left = new ArrayList<>(list.subList(0, mid));
        ArrayList<T> right = new ArrayList<>(list.subList(mid, list.size()));

        mergeSort(left, comparator);
        mergeSort(right, comparator);

        // Merge the two sorted halves back into the original list
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                list.set(k++, left.get(i++));
            } else {
                list.set(k++, right.get(j++));
            }
        }
        while (i < left.size()) {
            list.set(k++, left.get(i++));
        }
        while (j < right.size()) {
            list.set(k++, right.get(j++));
        }
    }

    // Binary search by airline name. The list MUST be sorted by name first.
    // Returns the position of the airline, or -1 if it is not found.
    // Time complexity: O(log n)
    public static int binarySearch(ArrayList<AirlineStats> list, String name) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int result = name.compareToIgnoreCase(list.get(mid).airline);

            if (result == 0) {
                return mid;
            } else if (result < 0) {
                high = mid - 1; // look in the left half
            } else {
                low = mid + 1;  // look in the right half
            }
        }
        return -1;
    }
}

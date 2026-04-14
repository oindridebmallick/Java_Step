import java.util.Arrays;

public class AccountLookup {
    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};
        String target = "accB";
        
        System.out.println("Input logs: " + Arrays.toString(logs));
        
        // Linear Search
        int firstOccur = -1;
        int comps = 0;
        for (int i = 0; i < logs.length; i++) {
            comps++;
            if (logs[i].equals(target)) {
                firstOccur = i;
                break;
            }
        }
        System.out.println("Linear first " + target + ": index " + firstOccur + " (" + comps + " comparisons)");

        // Binary Search Setup
        String[] sortedLogs = Arrays.copyOf(logs, logs.length);
        Arrays.sort(sortedLogs); // Sort required for binary search: accA, accB, accB, accC
        System.out.println("Sorted logs: " + Arrays.toString(sortedLogs));

        // Binary Search
        binarySearchWithCount(sortedLogs, target);
    }

    public static void binarySearchWithCount(String[] arr, String target) {
        int low = 0;
        int high = arr.length - 1;
        int comps = 0;
        int foundIndex = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comps++;
            int cmp = arr[mid].compareTo(target);
            if (cmp == 0) {
                foundIndex = mid;
                break; // Found one occurrence
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (foundIndex != -1) {
            int count = 1;
            int l = foundIndex - 1;
            while (l >= 0 && arr[l].equals(target)) {
                count++;
                l--;
            }
            int r = foundIndex + 1;
            while (r < arr.length && arr[r].equals(target)) {
                count++;
                r++;
            }
            System.out.println("Binary " + target + ": index " + foundIndex + " (" + comps + " comparisons), count=" + count);
        } else {
            System.out.println("Binary " + target + " not found (" + comps + " comparisons)");
        }
    }
}

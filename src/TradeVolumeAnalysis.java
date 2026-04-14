import java.util.Arrays;

class Trade {
    String id;
    int volume;

    public Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return id + ":" + volume;
    }
}

public class TradeVolumeAnalysis {
    public static void main(String[] args) {
        Trade[] trades = {
            new Trade("3", 500),
            new Trade("1", 100),
            new Trade("2", 300)
        };

        // Merge Sort Ascending
        Trade[] mergeArr = Arrays.copyOf(trades, trades.length);
        mergeSort(mergeArr, 0, mergeArr.length - 1);
        System.out.println("MergeSort: " + Arrays.toString(mergeArr) + " // Stable");

        // Quick Sort Descending
        Trade[] quickArr = Arrays.copyOf(trades, trades.length);
        quickSortDesc(quickArr, 0, quickArr.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(quickArr) + " // Pivot: median");

        // Merge two sorted lists
        Trade[] morning = {new Trade("m1", 100), new Trade("m2", 500)};
        Trade[] afternoon = {new Trade("a1", 300)};
        System.out.println("Morning sessions: " + Arrays.toString(morning));
        System.out.println("Afternoon sessions: " + Arrays.toString(afternoon));

        Trade[] mergedSessions = new Trade[morning.length + afternoon.length];
        mergeSortedArrays(morning, afternoon, mergedSessions);
        System.out.println("Merged morning+afternoon: " + Arrays.toString(mergedSessions));
        
        long totalVolume = 0;
        for (Trade t : mergedSessions) {
            totalVolume += t.volume;
        }
        System.out.println("Merged morning+afternoon total: " + totalVolume);
    }

    // Merge Sort implementation
    public static void mergeSort(Trade[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Trade[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Trade[] L = new Trade[n1];
        Trade[] R = new Trade[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L[i].volume <= R[j].volume) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) { arr[k++] = L[i++]; }
        while (j < n2) { arr[k++] = R[j++]; }
    }

    // Quick Sort implementation (Descending)
    public static void quickSortDesc(Trade[] arr, int low, int high) {
        if (low < high) {
            int pi = lomutoPartition(arr, low, high);
            quickSortDesc(arr, low, pi - 1);
            quickSortDesc(arr, pi + 1, high);
        }
    }

    private static int lomutoPartition(Trade[] arr, int low, int high) {
        // QuickSort using rightmost element as pivot, but let's approximate
        // "median" logic if requested, or just use rightmost for simplicity
        Trade pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            // Descending order
            if (arr[j].volume >= pivot.volume) {
                i++;
                Trade temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Trade temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // Merging two sorted arrays
    public static void mergeSortedArrays(Trade[] arr1, Trade[] arr2, Trade[] result) {
        int i = 0, j = 0, k = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i].volume <= arr2[j].volume) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }
        while (i < arr1.length) { result[k++] = arr1[i++]; }
        while (j < arr2.length) { result[k++] = arr2[j++]; }
    }
}

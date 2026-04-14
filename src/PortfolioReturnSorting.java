import java.util.Arrays;

class Asset {
    String name;
    double returnRate;
    double volatility;

    public Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() {
        return name + ":" + (int)returnRate + "%";
    }
}

public class PortfolioReturnSorting {
    public static void main(String[] args) {
        Asset[] portfolio = {
            new Asset("AAPL", 12, 0.15),
            new Asset("TSLA", 8, 0.25),
            new Asset("GOOG", 15, 0.12)
        };

        System.out.println("Input: " + Arrays.toString(portfolio));

        // Merge Sort Ascending by returnRate
        Asset[] mergeArr = Arrays.copyOf(portfolio, portfolio.length);
        mergeSort(mergeArr, 0, mergeArr.length - 1);
        System.out.println("Merge: " + Arrays.toString(mergeArr));

        // Quick Sort Descending by returnRate, Ascending by volatility on tie
        Asset[] quickArr = Arrays.copyOf(portfolio, portfolio.length);
        quickSort(quickArr, 0, quickArr.length - 1);
        System.out.println("Quick (desc): " + Arrays.toString(quickArr));
    }

    // Merge Sort
    public static void mergeSort(Asset[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Asset[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        Asset[] L = new Asset[n1];
        Asset[] R = new Asset[n2];
        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            // Ascending by returnRate (protecting stability essentially but primitives handles)
            if (L[i].returnRate <= R[j].returnRate) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // Quick Sort
    public static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(Asset[] arr, int low, int high) {
        Asset pivot = arr[high]; 
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (compareDescRetAscVol(arr[j], pivot) < 0) {
                i++;
                Asset temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Asset temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    private static int compareDescRetAscVol(Asset a1, Asset a2) {
        int retCmp = Double.compare(a2.returnRate, a1.returnRate);
        if (retCmp != 0) return retCmp;
        return Double.compare(a1.volatility, a2.volatility);
    }
}

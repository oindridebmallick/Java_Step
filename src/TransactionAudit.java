import java.util.ArrayList;
import java.util.List;

class Transaction {
    String id;
    double fee;
    String timestamp;

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class TransactionAudit {
    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));
        
        System.out.println("Input transactions:");
        for (Transaction t : transactions) {
            System.out.println(t.id + ", fee=" + t.fee + ", ts=" + t.timestamp);
        }

        // Bubble Sort (Ascending by fee)
        List<Transaction> bubbleList = new ArrayList<>(transactions);
        int[] passSwap = bubbleSortByFee(bubbleList);
        System.out.println("BubbleSort (fees): " + formatListFees(bubbleList) + " // " + passSwap[0] + " passes, " + passSwap[1] + " swaps");

        // Insertion Sort (Ascending by fee, then timestamp)
        List<Transaction> insertionList = new ArrayList<>(transactions);
        insertionSortByFeeAndTs(insertionList);
        System.out.println("InsertionSort (fee+ts): " + formatListFull(insertionList));

        // High-fee outliers
        System.out.print("High-fee outliers: ");
        boolean foundOutlier = false;
        for (Transaction t : transactions) {
            if (t.fee > 50.0) {
                System.out.print(t + " ");
                foundOutlier = true;
            }
        }
        if (!foundOutlier) {
            System.out.println("none");
        } else {
            System.out.println();
        }
    }

    public static int[] bubbleSortByFee(List<Transaction> list) {
        int n = list.size();
        int passes = 0, swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    // swap
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break;
        }
        return new int[]{passes, swaps};
    }

    public static void insertionSortByFeeAndTs(List<Transaction> list) {
        int n = list.size();
        for (int i = 1; i < n; ++i) {
            Transaction key = list.get(i);
            int j = i - 1;
            while (j >= 0 && compareFeeTs(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }
    }

    private static int compareFeeTs(Transaction t1, Transaction t2) {
        int feeComparison = Double.compare(t1.fee, t2.fee);
        if (feeComparison != 0) {
            return feeComparison;
        }
        return t1.timestamp.compareTo(t2.timestamp);
    }
    
    private static String formatListFees(List<Transaction> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).id).append(":").append(list.get(i).fee);
            if (i < list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
    
    private static String formatListFull(List<Transaction> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).id).append(":").append(list.get(i).fee).append("@").append(list.get(i).timestamp);
            if (i < list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

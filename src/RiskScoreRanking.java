import java.util.Arrays;

class Client {
    String id;
    int riskScore;
    double accountBalance;

    public Client(String id, int riskScore, double accountBalance) {
        this.id = id;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return id + "(" + riskScore + ")";
    }
}

public class RiskScoreRanking {
    public static void main(String[] args) {
        Client[] clients = {
            new Client("C", 80, 5000),
            new Client("A", 20, 10000),
            new Client("B", 50, 2000)
        };

        // Bubble Sort (Ascending by risk score)
        Client[] bubbleArr = Arrays.copyOf(clients, clients.length);
        int swaps = bubbleSortAscending(bubbleArr);
        System.out.print("Bubble (asc): [");
        for (int i = 0; i < bubbleArr.length; i++) {
            System.out.print(bubbleArr[i].id + ":" + bubbleArr[i].riskScore + (i < bubbleArr.length - 1 ? ", " : ""));
        }
        System.out.println("] // Swaps: " + swaps);

        // Insertion Sort (Descending by riskScore, then ascending or descending? Prompt says "riskScore DESC + accountBalance". Assuming balance DESC too or just anything for resolving ties)
        Client[] insertionArr = Arrays.copyOf(clients, clients.length);
        insertionSortDescAndBalance(insertionArr);
        System.out.print("Insertion (desc): [");
        for (int i = 0; i < insertionArr.length; i++) {
            System.out.print(insertionArr[i].id + ":" + insertionArr[i].riskScore + (i < insertionArr.length - 1 ? ", " : ""));
        }
        System.out.println("]");

        // Top 3 risks
        System.out.print("Top 3 risks: ");
        int topK = Math.min(3, insertionArr.length);
        for(int i = 0; i < topK; i++){
            System.out.print(insertionArr[i].id + "(" + insertionArr[i].riskScore + ")" + (i < topK - 1 ? ", " : ""));
        }
        System.out.println();
    }

    public static int bubbleSortAscending(Client[] arr) {
        int n = arr.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break;
        }
        return swaps;
    }

    public static void insertionSortDescAndBalance(Client[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Client key = arr[i];
            int j = i - 1;
            while (j >= 0 && compareDescRisk(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    private static int compareDescRisk(Client c1, Client c2) {
        int diff = Integer.compare(c2.riskScore, c1.riskScore); // Descending risk
        if (diff != 0) return diff;
        return Double.compare(c2.accountBalance, c1.accountBalance); // Descending balance for ties
    }
}

import java.util.Arrays;

public class RiskThresholdSearch {
    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};
        int target = 30;
        
        System.out.print("Sorted risks: [");
        for(int i = 0; i < risks.length; i++) System.out.print(risks[i] + (i < risks.length - 1 ? ", " : ""));
        System.out.println("]");

        // Linear Search
        int comps = 0;
        boolean found = false;
        for (int i = 0; i < risks.length; i++) {
            comps++;
            if (risks[i] == target) {
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Linear: threshold=" + target + " -> not found (" + comps + " comps)");
        }

        // Binary Search for floor/ceiling
        int low = 0;
        int high = risks.length - 1;
        int binComps = 0;
        
        int floor = -1;
        int ceiling = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            binComps++;
            if (risks[mid] == target) {
                floor = risks[mid];
                ceiling = risks[mid];
                break;
            } else if (risks[mid] < target) {
                floor = risks[mid];
                low = mid + 1;
            } else {
                ceiling = risks[mid];
                high = mid - 1;
            }
        }

        System.out.println("Binary floor(" + target + "): " + floor + ", ceiling: " + ceiling + " (" + binComps + " comps)");
    }
}

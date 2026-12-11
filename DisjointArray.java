
import java.util.*;

public class DisjointArray {
    public static void main(String[] args) {

        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        HashSet<Integer> set = new HashSet<>();

        // Store first array elements
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }

        boolean disjoint = true;

        // Check second array elements
        for (int i = 0; i < arr2.length; i++) {

            if (set.contains(arr2[i])) {
                disjoint = false;
                break;
            }
        }

        System.out.println(disjoint);
    }
}

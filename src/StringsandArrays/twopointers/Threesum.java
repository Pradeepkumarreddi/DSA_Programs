package StringsandArrays.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Threesum {

    public static List<List<Integer>> threesum(int[] arr) {

        // Result list to store all unique triplets that sum to zero
        List<List<Integer>> result = new ArrayList<>();

        // Array must be sorted for two-pointer technique to work properly
        // (Note: In this code sorting is done in main(), but ideally should be inside this method)
        
        for (int i = 0; i < arr.length - 2; i++) {  // -2 because we need space for left & right

            // Skip duplicate values for i (very important to avoid duplicate triplets)
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            // Use two pointers to find the other two numbers
            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];

                if (sum == 0) {
                    // Found a valid triplet → add it to result
                    result.add(Arrays.asList(arr[i], arr[left], arr[right]));

                    // Skip all duplicate values of left pointer
                    while (left < right && arr[left] == arr[left + 1]) {
                        left++;
                    }

                    // Skip all duplicate values of right pointer
                    while (left < right && arr[right] == arr[right - 1]) {
                        right--;
                    }

                    // Move both pointers after skipping duplicates
                    left++;
                    right--;
                } 
                else if (sum < 0) {
                    // Sum is too small → we need a larger number → move left pointer right
                    left++;
                } 
                else {
                    // Sum is too large → we need a smaller number → move right pointer left
                    right--;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {-4, -1, -1, 0, 1, 2, 3};

        // Sort the array (required for the algorithm)
        Arrays.sort(arr);

        // Optional: print sorted array to verify
        System.out.println("Sorted array: " + Arrays.toString(arr));

        List<List<Integer>> result = threesum(arr);

        System.out.println("Triplets that sum to zero:");
        System.out.println(result);
        // Expected output: [[-1, -1, 2], [-1, 0, 1]]
    }
}
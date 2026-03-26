package StringsandArrays.twopointers;

import java.util.Scanner;

public class TwoSum_sortedarray {
	public static void findTarget(int arr[], int target) {
		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			int sum = arr[left] + arr[right];
			if (sum == target) {
				System.out.println("elements are: " + arr[left] + " " + arr[right]);
				return;
			//sorted array so target is high so move to next index
			} else if (sum < target) {
				left++;

			} else {
				right--;
			}
		}
		System.out.println("Not found");
	}

	public static void main(String[] args) {
		int arr[] = { 4, 8, 33, 54, 75 };
		Scanner src = new Scanner(System.in);
		int target = src.nextInt();
		findTarget(arr, target);
		src.close();
	}

}

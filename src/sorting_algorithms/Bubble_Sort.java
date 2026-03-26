package sorting_algorithms;

import java.util.Scanner;

//that repeatedly compares adjacent elements and swaps them if they are in the wrong order. 
//The largest elements “bubble up” to the end of the array after each pass
//— that’s why it’s called Bubble Sort.

//Steps:   
//1.Start from the first element.
//2.Compare it with the next element.
//3.If the first is greater than the second, swap them.
//4.Move to the next pair and repeat.
//5.After one full pass, the largest element moves to the end.
//6.Repeat the process for the remaining unsorted part.
public class Bubble_Sort {
	public static void bubbleSort(int arr[]) {
		int l = arr.length;
		boolean swapped;
		for (int i = 0; i < l - 1; i++) {
			swapped = false;
			for (int j = 0; j < l - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swapped = true;
				}

			}
			if (!swapped)
				break;
		}
		System.out.println("after bubble sort: ");
		for (int b : arr) {
			System.out.print(b);
		}

	}

	public static void main(String[] args) {
		Scanner src = new Scanner(System.in);
		System.out.println("Enter the number of elements in an array:");

		int n = src.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter array elements: ");
		for (int i = 0; i < n; i++) {
			arr[i] = src.nextInt();
		}
		System.out.println("Array Elements: ");
		for (int a : arr) {
			System.out.print(a);
		}
		bubbleSort(arr);

		src.close();

	}

}

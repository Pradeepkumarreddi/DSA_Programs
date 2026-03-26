package StringsandArrays.slidingwindow;
import java.util.Scanner;

public class Maxsum_subarray_of_size_k {
	public static int maxsumSubarray(int arr[],int k){
		int currentSum=0;
		int maxSum=0;
		
		for(int j=0;j<k;j++) {
			currentSum+=arr[j];
			
		}
		maxSum=currentSum;
		for(int i=k;i<arr.length;i++) {
			currentSum=currentSum-arr[i-k]+arr[i];
			maxSum=Math.max(maxSum, currentSum);
			
		}
		return maxSum;
		
	}

	public static void main(String[] args) {
		int arr[]= {7,6,9,20,25,43};
		Scanner src=new Scanner(System.in);
		int k=3;
		int max=maxsumSubarray(arr,k);
		System.out.println(max);
		src.close();
		
		

	}

}

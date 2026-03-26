package StringsandArrays.twopointers;

public class removing_duplicates_from_sortedarray{
	public static int duplicates(int arr[]) {
		//same array with different indices and we compare the second element of the array with the first because it is a 
		//sorted array so duplicate will be the next element of the before element so we compares and if it is equal we skip 
		//and if it is not equal then we replace the skipped index value  the not equal element so it contains unique element
		//at the staring and duplicates at the ending and if we print upto only the unique elements then it is removal of duplicates
		int f=0;
		for(int s=1;s<arr.length;s++) {
			if(arr[f]!=arr[s]) {
				f++;
				arr[f]=arr[s];
			}
		}
		return f+1;
		
	}

	public static void main(String[] args) {
		int arr[]= {1,1,2,3,5,5,6};
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		int f=duplicates(arr);
		System.out.println();
		for(int i=0;i<f;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}

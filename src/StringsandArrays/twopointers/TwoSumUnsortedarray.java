


package StringsandArrays.twopointers;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class TwoSumUnsortedarray {
	public int[] twoSum(int[] nums, int target) {
        //to store nums[i] and index value
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int remaining=target-nums[i];
            if(map.containsKey(remaining)){
                return new int[]{map.get(remaining),i};
            }
            map.put(nums[i],i);
        }

       return new int[]{};
        
}

	public static void main(String[] args) {
		int nums[]=new int[5];
		Scanner src=new Scanner(System.in);
		System.out.println("target");
		int target=src.nextInt();
		System.out.println("array:");
		for(int i=0;i<5;i++) {
			nums[i]=src.nextInt();
		}
		
		TwoSumUnsortedarray t=new TwoSumUnsortedarray();
		System.out.print(Arrays.toString(t.twoSum(nums, target)));
	}

}


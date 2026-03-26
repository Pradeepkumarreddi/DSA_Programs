import java.util.Scanner;
//leetCode 33
public class SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        int l=0;
        int h=nums.length-1;
        int mid=0;
        while(l<=h){
            mid=(l+h)/2;
            if(target==nums[mid]) {return mid;}
            //check whether the left part from mid is in sorted or not
            //how it is done is check whether nums[l]<=num[mid] 
            else if(nums[l]<=nums[mid]){
                if(target>=nums[l]&&target<nums[mid]){
                    h=mid-1;
                }else{
                    l=mid+1;
                }
            }
            //checking right sorted part 
            else{
                if(target>nums[mid]&&target<=nums[h]){
                    l=mid+1;
                }else{
                    h=mid-1;
                }
            } 
        }
         return -1;
        
    }
    
    public static void main(String[] args) {
		int nums[]= {4,5,6,7,0,1,2};
		Scanner src=new Scanner(System.in);
		int target=src.nextInt();
		SearchInRotatedSortedArray s=new SearchInRotatedSortedArray();
		System.out.println(s.search(nums,target));
		src.close();
		
	}
    
    
    
}



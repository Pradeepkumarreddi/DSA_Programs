//You are given an array representing heights of vertical lines.
//Find the maximum water container that can be formed.
//heights of container is given we have width by subtracting the both sides of the container
//i mean the left height and the right height
//and area of the container is the area of the rectangle and the height should be the minimum of the two heights 
//otherwise it overflows 


package StringsandArrays.twopointers;
public class Container_with_most_water {
	public static int Maxwater(int height[]) {
		int left=0;
		int right=height.length-1;
		int maxwater=0;
		
		while(left<right) {
			int h=Math.min(height[left], height[right]);
			int width=right-left;
			
			int area=h*width;
		
			maxwater=Math.max(maxwater, area);
			if(height[left]<height[right]) {
				left++;
			}
			else right--;
		}
		return maxwater;
	}
	

	public static void main(String[] args) {
		
		int height[]= {1,8,6,2,5,4,8,3,7};
		System.out.println(height.length);
		
		System.out.println(Maxwater(height));
		
	}

}


public class Lifttimetotal {
	public static int totalTime(int[] floors) {
		int totaltime=0;
	
		int floortime;
		for(int i=0;i<floors.length-1;i++) {
			int secs=floors[i]-floors[i+1];
			if(secs<0) secs=-1*secs;
			
			floortime=(secs*2)+1;
			
			totaltime+=floortime;
		}
		
		
		return totaltime;
		
	}
	public static void main(String[] args) {
		int[] floors= {1,5,2,3,0};
		System.out.println(totalTime(floors));
		
		
	}

}


import java.util.*;

public class MergeIntervals {

    public static int[][] Merge(int[][] intervals)
    {
        if(intervals.length==0)
        {
            return new int[0][0];
        }
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> merged=new ArrayList<>();
          
        int[] current=intervals[0];
        merged.add(current);//First interval going into the ArrayList

        for(int[] interval:intervals)
        {
            int currentEnd=current[1];
            int nextStart=interval[0];
            int nextEnd=interval[1];

            if(nextStart<=currentEnd)
            {
                current[1]=Math.max(currentEnd,nextEnd);
            }
            else{
                current=interval;
                merged.add(current);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
    public static void main(String[] args) {
        int[][] intervals={{1,3},{2,6},{8,10},{15,18}};
        int[][] result=Merge(intervals);

        System.out.println("Merged Intervals");
        for(int[] interval:result)
        {
            System.out.println(Arrays.toString(interval));
        }

    }
    
}

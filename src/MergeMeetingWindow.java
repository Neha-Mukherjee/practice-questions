import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeMeetingWindow {
    public static int[][] mergeIntervals(int [][] intervals){
        if (intervals == null || intervals.length == 0 || intervals[0] == null || intervals[0].length == 0) {
            return new int[0][0];
        }
        Arrays.sort(intervals, Comparator.comparingInt(row -> row[0]));
       List<int[]> list = new ArrayList<>();
       int[] currInterval = intervals[0];
       int rows = intervals.length;
       for(int i = 1 ; i<rows;i++){
           if(currInterval[1]>=intervals[i][0])
           {
              currInterval[1]   = Math.max(currInterval[1],intervals[i][1]);

               }
           else
           {
               list.add(currInterval);
               currInterval = intervals[i];

           }
       }
       list.add(currInterval);
        int[][] intArray2D = list.toArray(new int[0][]);
        return intArray2D;
    }

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{2,6},{8,10},{10,12}};
        System.out.println(Arrays.deepToString(mergeIntervals(intervals)));
    }
}
//currInterval[0]	Current start
//currInterval[1]	Current end
//intervals[i][0]	Next start
//intervals[i][1]	Next end

//
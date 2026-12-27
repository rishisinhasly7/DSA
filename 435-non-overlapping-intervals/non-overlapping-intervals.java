class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int count = 0; 

        Arrays.sort(intervals, 
       Comparator.comparingInt((int[] a) -> a[0])
              .thenComparingInt(a -> a[1]));
        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i=1;i<intervals.length;i++){
            if(end > intervals[i][0]){
                end = Math.min(end , intervals[i][1]);
                count++;
            }else{
                end = intervals[i][1];
                start = intervals[i][0];
            }
        }
        return count;
    }
}
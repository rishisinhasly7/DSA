class Solution {
    public int[][] merge(int[][] intervals) {
    Arrays.sort(intervals, 
    Comparator.comparingInt((int[] a) -> a[0])
              .thenComparingInt(a -> a[1]));   
    ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
    int start = intervals[0][0];
    int end = intervals[0][1];
    int index = 0;
    for(int i = 1;i < intervals.length ;i++){
        if(intervals[i][0] <= end){
            end = Math.max(end , intervals[i][1]);
        }else{
            arr.add(new ArrayList<>(Arrays.asList(start , end)));
            start = intervals[i][0];
            end = intervals[i][1];
        }
    }
    arr.add(new ArrayList<>(Arrays.asList(start , end)));
    int[][] ans = new int[arr.size()][2];
    for(int i = 0; i< arr.size();i++){
        ans[i][0] = arr.get(i).get(0);
        ans[i][1] = arr.get(i).get(1);
    }
    return ans;         
    }
}
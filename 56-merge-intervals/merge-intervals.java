class Solution {
    public int[][] merge(int[][] intervals) {
    List<List<Integer>> arr = new ArrayList<>(); 
    Arrays.sort(intervals ,
    Comparator.comparingInt((int [] a) -> a[0])
            .thenComparingInt(a -> a[1]));

    int start = intervals[0][0];
    int end = intervals[0][1];

    int value = 0;

    for(int i = 1 ; i < intervals.length ; i++){
            if(intervals[i][0] <= end){
                end = Math.max(end , intervals[i][1]);
            }else{
                arr.add(new ArrayList(Arrays.asList(start , end)));
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }
        arr.add(new ArrayList(Arrays.asList(start , end)));

    int[][] result = new int[arr.size()][2];
    for(int i= 0 ; i < arr.size() ; i++){
        result[i][0] = arr.get(i).get(0);
        result[i][1] = arr.get(i).get(1);
        }
        return result;
    }

}
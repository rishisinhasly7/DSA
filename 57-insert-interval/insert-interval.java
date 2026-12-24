class Solution {
    public int[][] insert(int[][] nums, int[] newInterval) {
        int index = 0;
        List<List<Integer>> arr = new ArrayList<>();
        while(index < nums.length && nums[index][1] < newInterval[0]){
            arr.add(new ArrayList(Arrays.asList(nums[index][0] , nums[index][1])));
            index++;
        }

        while(index < nums.length && nums[index][0] <= newInterval[1]){
            newInterval[0] = Math.min(nums[index][0] , newInterval[0]);
            newInterval[1] = Math.max(nums[index][1] , newInterval[1]);
            index++;
        }

        arr.add(new ArrayList(Arrays.asList( newInterval[0] , newInterval[1])));
        
        while(index < nums.length){
            arr.add(new ArrayList(Arrays.asList(nums[index][0] , nums[index][1])));
            index++;
        }

        int[][] result = new int[arr.size()][2];

        for(int i = 0; i < arr.size() ; i++){
            result[i][0] = arr.get(i).get(0);
            result[i][1] = arr.get(i).get(1);
        } 

        return result;
      
    }
}
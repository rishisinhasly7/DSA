class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int index = 0;

        List<Integer> arr = new ArrayList<>();

        while(index < nums.length){
            int j = nums[index] - 1;
            
            if(nums[index] != nums[j]){
                int temp = nums[j];
                nums[j] = nums[index];
                nums[index] = temp;
            }else{
                index++;
            }
        }
        for(int i = 0; i< nums.length ;i++){
            if(nums[i] != i + 1) arr.add(nums[i]);
        }
        return arr;
    }
}
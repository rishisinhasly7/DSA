class Solution {
    public int firstMissingPositive(int[] nums) {
        // if(nums.length == 1){
        //     if(nums[0] == 1) return 2;
        //     return 1;
        // }
        int index = 0;
        while(index < nums.length){
            int j = nums[index] - 1;
            if(nums[index] > 0 && nums[index] < nums.length && nums[index] != nums[j]){
                int temp = nums[j];
                nums[j] = nums[index];
                nums[index] = temp;
            }else{
                index++;
            }
        }

        for(int i = 0 ;i < nums.length ; i++){
            if(nums[i] != i + 1) return i + 1;
        }
        return nums[nums.length - 1] == nums.length ? nums.length + 1 : nums.length - 1;
    }
}
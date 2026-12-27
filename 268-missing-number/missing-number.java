class Solution {
    public int missingNumber(int[] nums) {
        for(int i = 0;i<nums.length;i++){
            while(nums[i] < nums.length && nums[i] != nums[nums[i]]){
                int temp = nums[i];
                nums[i] = nums[nums[i]];
                nums[temp] = temp;
            }
        }
        // if(nums[nums.length - 1] < nums.length){
        //     int temp = nums[nums.length - 1];
        //     nums[nums.length - 1] = nums[nums[nums.length - 1]];
        //     nums[temp] = temp;
        //     }
        
        for(int i =0;i<nums.length;i++){
            if( i != nums[i]) return i;
        }
        return nums.length ;
    }
}
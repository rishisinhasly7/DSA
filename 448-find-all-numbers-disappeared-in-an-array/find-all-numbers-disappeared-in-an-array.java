class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int i = 0;
        List<Integer> arr = new ArrayList<>();
        while(i < nums.length){
            int j = nums[i] - 1;
            if(nums[i] != nums[j]){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }else{
                i++;
            }
        }

        for(int j = 0;j<nums.length ;j++){
             if(nums[j] != j + 1) arr.add(j+1);
        }
        return arr;
    }
}
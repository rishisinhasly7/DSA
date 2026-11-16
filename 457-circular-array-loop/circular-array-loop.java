class Solution {
 public boolean circularArrayLoop(int[] nums) {
        for(int i = 0;i <nums.length;i++){
            boolean isForward = nums[i] >= 0;
            int slow = i , fast= i;

            while(true){
                slow = findIndex(nums , isForward , slow);
                fast = findIndex(nums , isForward , fast);

                if(fast != -1) fast = findIndex(nums , isForward , fast);

                if(slow == -1 || fast == -1 || slow == fast) break;
            }
        if(slow != -1 && slow == fast) return true;
        }
        return false;
    }
   int findIndex(int[] nums , boolean isForward , int currIndex){
        boolean direction = nums[currIndex] >= 0;
        if(direction != isForward){
            return -1;
        }

        int nextIndex = (currIndex + nums[currIndex]) % nums.length;

        if(nextIndex < 0) nextIndex += nums.length;

        if(currIndex == nextIndex) return -1;

        return nextIndex;
   }
}
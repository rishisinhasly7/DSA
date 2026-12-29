class Solution {
    public int findKthPositive(int[] arr, int k) {
        int index = 0;
        int max = 2000;

        List<Integer> nums = new ArrayList<>();

        int [] lst = new int[max + 1];
        Arrays.fill(lst , 0);
        for(int i = 0 ; i <arr.length ;i++){
            lst[arr[i]] = 1;
        }

        for(int i =1 ; i < max + 1 ;i++){
            if(lst[i] == 0) nums.add(i);
        }
        return nums.get(k - 1);
    }
}
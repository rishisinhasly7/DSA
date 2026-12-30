class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> hash = new HashMap<>();
        for(String str : arr){
            hash.put(str , hash.getOrDefault(str , 0) + 1);
        }
        int count = 1;
        for(String str : arr){
            if(hash.get(str) == 1){
                if(count == k) return str;
                count++;
            } 
        }
        return "";
    }
}
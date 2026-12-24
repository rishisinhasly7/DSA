class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        int i = 0;
        int j = 0;

        List<List<Integer>> arr = new ArrayList<>();

        while(i < firstList.length && j < secondList.length){
            boolean condition_one = firstList[i][0] >= secondList[j][0] && firstList[i][0] <= secondList[j][1];

            boolean condition_two = firstList[i][0] <= secondList[j][0] && firstList[i][1] >= secondList[j][0];

            if(condition_one || condition_two){
                arr.add(new ArrayList(Arrays.asList(Math.max(firstList[i][0],secondList[j][0]) , Math.min(secondList[j][1] , firstList[i][1]))));
            }
            
            if(firstList[i][1] < secondList[j][1]){
                i++;
            }else{
                j++;
            }
        }
        System.out.println(arr.size());
        int[][] result = new int[arr.size()][2];
        for(int k = 0;k < arr.size(); k++){
            
            result[k][0] = arr.get(k).get(0); 
            result[k][1] = arr.get(k).get(1);
        }
        return result;
    }
}
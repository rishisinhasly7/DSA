class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        
      
Arrays.sort(trips, Comparator.comparingInt((int[] a) -> a[1])
                             .thenComparingInt(a -> a[2]));   


        PriorityQueue<int[]> pq = new PriorityQueue<>((a , b) -> Integer.compare(a[2] , b[2]));
        
        int passengers = trips[0][0];
        if(passengers > capacity) return false;
        
        pq.offer(trips[0]);

        for(int i=1 ; i < trips.length ; i++){
           while (!pq.isEmpty() && pq.peek()[2] <= trips[i][1]) {
                int[] old = pq.poll();
                passengers -= old[0];
            }
                pq.offer(trips[i]);
                passengers += trips[i][0];
               if (passengers > capacity) return false;
        }
        
        return  true ;
    }
}
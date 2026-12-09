class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        
        int n = capital.length;
        int[][] data = new int[n][];
        int index = 0;
        int totalProject = 0;
        int totalCapital = w;

        for(int i=0 ; i<n ; i++){
            int[] pair = new int[2];
            pair[0] = capital[i];
            pair[1] = profits[i]; 
            
            data[index] = pair;
            index++;
        }

        
        Arrays.sort(data, (a, b) -> a[0] - b[0]);
        
        PriorityQueue<Integer> pq = new PriorityQueue<>(
                                            Collections.reverseOrder());

        int i = 0;

        while(totalProject < k){

            while(i<n && data[i][0] <= totalCapital){
                pq.add(data[i][1]);
                i++;
            }

            if(pq.isEmpty()){
                return totalCapital;
            }

            int profit = pq.poll();
            totalCapital += profit;
            totalProject++;
        }

        return totalCapital;
    }
}
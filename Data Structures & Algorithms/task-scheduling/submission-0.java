class Solution {
    public int leastInterval(char[] tasks, int n) {

        int len = tasks.length;

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a , b) -> b - a
        );

        int maxFreq = 0;
        int numberWithMaxFreq = 0;

        HashMap<Character,Integer> hm = new HashMap<>();

        for(int i=0 ; i<len ; i++){
            hm.put(tasks[i] , hm.getOrDefault(tasks[i] , 0) + 1);
        }

        for(Map.Entry<Character,Integer> entry : hm.entrySet()){
            int freq = entry.getValue();
            char letter = entry.getKey();

            if(freq > maxFreq){
                numberWithMaxFreq = 1;
            }
            else if(freq == maxFreq){
                numberWithMaxFreq++;
            }

            maxFreq = Math.max(maxFreq , freq);
            pq.offer(freq);
        }

        int intervals = Math.max( len , (((maxFreq - 1)*(n + 1)) + numberWithMaxFreq) );

        return intervals;
    }
}

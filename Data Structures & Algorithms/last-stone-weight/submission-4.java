class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> hm = new PriorityQueue<>(Collections.reverseOrder());

        for(int i=0 ; i<stones.length ; i++){
            hm.offer(stones[i]);
        }

        while(hm.size() > 1){
            int top1 = hm.poll();
            int top2 = hm.poll();

            int net = top1 - top2;
            if(net > 0){
                hm.offer(net);
            }
        }

        return !hm.isEmpty() ? hm.poll() : 0 ;
    }
}

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> hm = new PriorityQueue<>(Collections.reverseOrder());

        for(int i=0 ; i<stones.length ; i++){
            hm.offer(stones[i]);
        }

        while(hm.size() > 1){
            int top1 = hm.poll();
            int top2 = hm.poll();

            if(top1 == top2){
                continue;
            }
            else if(top1 < top2){
                hm.offer(top2 - top1);
            }
            else{
                hm.offer(top1 - top2);
            }
        }

        return !hm.isEmpty() ? hm.poll() : 0 ;
    }
}

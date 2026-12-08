class Solution {
    class Pair{
        int freq;
        char ch;

        Pair(int freq , char ch){
            this.freq = freq;
            this.ch = ch;
        }
    }

    public String longestDiverseString(int a, int b, int c) {
        
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (x,y) -> y.freq - x.freq
        );

        if(a!=0) pq.offer(new Pair(a , 'a'));
        if(b!=0) pq.offer(new Pair(b , 'b'));
        if(c!=0) pq.offer(new Pair(c , 'c'));
        
        StringBuilder sb = new StringBuilder();

        while(!pq.isEmpty()){

            if(sb.length() < 2 ){
                Pair top = pq.poll();
                sb.append(top.ch);
                if(top.freq > 1){
                    pq.offer(new Pair(top.freq-1 , top.ch));
                }
                continue;
            }

            Pair top = pq.poll();

            if(sb.charAt(sb.length() - 1) == top.ch &&
                    sb.charAt(sb.length() - 2) == top.ch){

                if(!pq.isEmpty()){
                    Pair topSecond = pq.poll();
                    sb.append(topSecond.ch);
                    if(topSecond.freq > 1){
                        pq.offer(new Pair(topSecond.freq-1 , topSecond.ch));
                    }

                }else{
                    break;
                }

                pq.offer(top);
                continue;
            }
            else{
                sb.append(top.ch);
                if(top.freq > 1){
                    pq.offer(new Pair(top.freq-1 , top.ch));
                }
                continue;
            }  
        }

        String result = sb.toString();
        return result;
    }
}
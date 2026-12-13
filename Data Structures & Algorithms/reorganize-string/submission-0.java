class Solution {
    class Pair{
        int freq;
        char elem;

        Pair(int freq, char elem){
            this.freq = freq;
            this.elem = elem;
        }
    }

    public String reorganizeString(String s) {
        int n = s.length();

        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0 ; i<n ; i++){
            char ch = s.charAt(i);
            hm.put(ch , hm.getOrDefault(ch , 0) + 1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a,b) -> b.freq - a.freq
        );

        for(Map.Entry<Character,Integer> entry: hm.entrySet()){
            int freq = entry.getValue();
            char elem = entry.getKey();

            pq.offer(new Pair(freq , elem));
        }

        StringBuilder sb = new StringBuilder();

        while(!pq.isEmpty()){

            //initial element
            if(sb.length() < 1){
                Pair top = pq.poll();
                sb.append(top.elem);
                if(top.freq - 1 > 0){
                    pq.offer(new Pair(top.freq-1,top.elem));
                }
                continue;
            }

            int last = sb.charAt(sb.length() - 1);
            Pair top = pq.poll();
            if(top.elem != last){
                sb.append(top.elem);
                if(top.freq - 1 > 0){
                    pq.offer(new Pair(top.freq-1,top.elem));
                }
            }
            else if( !pq.isEmpty() && top.elem == last){
                
                Pair secondTop = pq.poll();
                sb.append(secondTop.elem);
                if(secondTop.freq - 1 > 0){
                    pq.offer(new Pair(secondTop.freq-1 , secondTop.elem));
                }
                pq.offer(top);
                
            }
            else{
                return "";
            }
        }

        String ans = sb.toString();
        return ans.length() != n ? "" : ans;
    }
}
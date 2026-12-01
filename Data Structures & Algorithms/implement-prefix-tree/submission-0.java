class TrieNode{
    boolean isEnd;
    TrieNode[] next;

    public TrieNode(){
        isEnd = false;
        next = new TrieNode[26];
    } 
}

class PrefixTree {

    TrieNode root;

    public PrefixTree() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr = root;
        String wordT = word.toLowerCase();

        for(int i=0 ; i<wordT .length() ; i++){
            int index = wordT .charAt(i) - 'a';

            if(curr.next[index] == null){
                TrieNode temp = new TrieNode();
                curr.next[index] = temp;
                curr = temp;
            }
            else{
                curr = curr.next[index];
            }
        } 
        
        curr.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode curr = root;
        String wordT  = word.toLowerCase();

        for(int i=0 ; i<wordT .length() ; i++){
            int index = wordT .charAt(i) - 'a';

            if(curr.next[index] == null){
                return false;
            }
            
            curr = curr.next[index];
        } 

        if(curr.isEnd == true){
            return true;
        }

        return false;
    }

    public boolean startsWith(String prefix) {
        TrieNode curr = root;
        String prefixT = prefix.toLowerCase();

        for(int i=0 ; i<prefixT.length() ; i++){
            int index = prefixT.charAt(i) - 'a';

            if(curr.next[index] == null){
                return false;
            }
            
            curr = curr.next[index];
        } 

        return true;
    }
}

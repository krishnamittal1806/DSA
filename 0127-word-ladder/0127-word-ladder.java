class Pair{
    String first ;
    int second;
    public Pair(String first , int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // BFS 
        HashSet<String> set = new HashSet<>();
        for( String s : wordList){
            set.add(s);
        }

        Queue<Pair> q = new LinkedList<>();
        q.add( new Pair(beginWord , 1));
        set.remove(beginWord);

        while( !q.isEmpty()){
            String word = q.peek().first;
            int dis = q.peek().second;
            q.remove();

            if( word.equals(endWord)) return dis;

            for( int i = 0; i < word.length() ; i++){
                char[] replacedCharArray = word.toCharArray();
                for(char ch = 'a' ; ch <= 'z' ; ch++){
                    replacedCharArray[i] = ch;
                    String replacedWord = new String(replacedCharArray);

                    if(set.contains(replacedWord)){
                        set.remove(replacedWord);
                        q.add(new Pair(replacedWord , dis + 1));
                    }
                }

            }
        }

        return 0;
    }
}
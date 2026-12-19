class Solution {
    HashMap<String , Integer> map ;
    List<List<String>> ans ;

    private void dfs( String word , List<String> seq , String b ){
        if(word.equals(b)){
            List<String> dup = new ArrayList<>(seq);
            Collections.reverse(dup);
            ans.add(dup);
            return ;
        }

        int steps = map.get(word);
        for( int i = 0; i < word.length() ; i++){
            char[] replacedCharArray = word.toCharArray();
            for( char ch = 'a' ; ch <= 'z' ; ch++){
                replacedCharArray[i] = ch;
                String replacedWord = new String(replacedCharArray);

                if( map.containsKey(replacedWord) && map.get(replacedWord) + 1 == steps){
                        seq.add(replacedWord);
                        dfs(replacedWord , seq , b);
                        seq.remove(seq.size() - 1); // backtrack
                }
            }
        }
    }

    public List<List<String>> findLadders(String b, String e, List<String> words) {
        map = new HashMap<>();
        map.put(b , 1);
    
        // step 1 -> apply the WL1 and find the min steps
        HashSet<String> set = new HashSet<>();
        for(String s : words){
            set.add(s);
        }

        Queue<String> q = new LinkedList<>();
        q.add(b);

        set.remove(b);
        while( !q.isEmpty()){
            String word = q.peek();
            int steps = map.get(word);
            q.poll();

            if( word.equals(e)) break;

            for( int i = 0; i < word.length() ; i++){
                char[] replacedCharArray = word.toCharArray();
                for( char ch = 'a' ; ch <= 'z' ; ch++){
                    replacedCharArray[i] = ch;
                    String replacedWord = new String(replacedCharArray);

                    if( set.contains(replacedWord)){
                        set.remove(replacedWord);
                        q.add( replacedWord);
                        map.put(replacedWord , steps + 1 );
                    }
                }

            }
        }

        ans = new ArrayList<>();
        if( map.containsKey(e)){
            List<String> seq = new ArrayList<>();
            seq.add(e);
            dfs(e , seq , b);
        }

        return ans;


    }
}
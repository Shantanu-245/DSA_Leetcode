class Solution {
    public int countPrefixes(String[] words, String s) {
        int count = 0;
        for(String word : words){
            if(word.length() <= s.length() && s.substring(0, word.length()).equals(word)){
                count++;
            }
        }
        return count;
    }
}
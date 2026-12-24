class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String res = "";
        for(String str : words){
            res += str;
            if(s.equals(res)){
                return true;
            }
            if(res.length() > s.length()){
                return false;
            }
        }
        return false;
    }
}
class Solution {
    public boolean isSubsequence(String s, String t) {
        
        return sub(s,t,0,0);
        
    }
    boolean sub(String s, String t, int idx1, int idx2){
        if(idx1 >= s.length()) return true;
        if(idx2 >= t.length() ) return false;

        if(s.charAt(idx1) == t.charAt(idx2)){
            return sub(s,t,idx1 + 1, idx2 + 1);
        }
        return sub(s,t,idx1,idx2 + 1);

    }
}
class Solution {
    Boolean[][] memo;
    public boolean checkValidString(String s) {
        memo = new Boolean[s.length()][s.length()+1];


        return dfs(0,0,s);
    }

    public boolean dfs(int index, int pcount, String s){
        if(pcount < 0) return false;

        if(index == s.length()  ) return pcount == 0;
        if(memo[index][pcount] != null ) return memo[index][pcount];
 


        char c = s.charAt(index);
        boolean result = false;

        if(c == '('){
            result =  dfs(index + 1, pcount + 1, s);
        }
        else if(c == ')'){
            result =  dfs(index  + 1, pcount - 1, s);
        }
        else{
            result =  dfs(index + 1, pcount, s) || dfs(index + 1, pcount + 1, s)  
            || dfs(index + 1, pcount -1, s);
        }
        memo[index][pcount] = result;
        return result;
    }
}

class Solution {
    public HashMap<Integer,Integer> memo;

    public int minCostClimbingStairs(int[] cost) {
        memo = new HashMap<>();



        return Math.min(dfs(cost,0),dfs(cost,1));
        
    }
    public int dfs(int[] cost, int index){

        if(memo.containsKey(index)) return memo.get(index);

        if( index >= cost.length){
            return 0;
        }
        memo.put(index,cost[index] + Math.min(dfs(cost,index + 1),dfs(cost,index + 2)));
        return memo.get(index);

    }
}

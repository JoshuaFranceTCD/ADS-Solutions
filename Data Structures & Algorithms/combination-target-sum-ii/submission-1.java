class Solution {

    //brute force solution : too inefficient


    // 

    HashSet<List<Integer>> res;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // sort the array to avoid duplicates (see below)
        Arrays.sort(candidates);
        res = new HashSet<>();
        backtrack(candidates,new ArrayList<>(),0,target);

        return new ArrayList<>(res);
        
    }

    public void  backtrack(int[] candidates, ArrayList<Integer> cur,int index, int target ){

        if(target < 0 || index >= candidates.length){
            return;
        }

        cur.add(candidates[index]);
        int newTarget = target - candidates[index];


        if(newTarget == 0){
            res.add(new ArrayList<Integer>(cur));
        }
        backtrack(candidates,cur,index + 1, newTarget);
        cur.removeLast();
        //System.out.println(cur);
        int i = index;
        while(i + 1 < candidates.length &&candidates[i+1] == candidates[i]){
            i++;
        }
        backtrack(candidates,cur,i + 1, target);



    }
}

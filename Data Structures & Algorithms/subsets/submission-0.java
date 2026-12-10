class Solution {

    public List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {

       res = new ArrayList<>();
       res.add(new ArrayList<>());


       backtrack(nums,new ArrayList<>(),0 );




       return res;

    
    }

    public void backtrack(int [] nums, ArrayList<Integer> cur, int index){

        if( index >= nums.length ) return;

        cur.add(nums[index]);
        //System.out.println(cur);
        if(!res.contains(cur)){
            res.add(new ArrayList<Integer>(cur));
        }
        backtrack(nums,cur,index + 1);
        cur.removeLast();
        backtrack(nums,cur,index+1);



    }
    
}

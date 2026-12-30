class Solution {
    HashMap<Integer,Integer> memo;
    public int jump(int[] nums) {

        memo = new HashMap<>();
        return dfs(nums,0);
        
    }

    public int dfs(int [] nums, int index){
        if(memo.containsKey(index)){
            return memo.get(index);
        }

        if(index >= nums.length - 1) {
            return 0;
        }
        /*
        for(int s = 0; s < index; s++){
            System.out.print("   ");
        }
        System.out.println(" c");
        System.out.println(Arrays.toString(nums));
        */
        int min = 1001;
        for(int i = 1; i <= nums[index]; i++){
            min = Math.min(min,dfs(nums,index + i) + 1);
        }
        memo.put(index,min);
        return min;



    }
}

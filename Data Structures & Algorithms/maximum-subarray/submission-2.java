class Solution {
    public int maxSubArray(int[] nums) {

        int max = nums[0];
        int window = 0;

        for(int n : nums){
            window += n;
            max = Math.max(max,window);
            if(window < 0) window = 0;
        }

        return max;
        
    }
}

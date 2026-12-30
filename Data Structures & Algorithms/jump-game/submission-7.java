class Solution {
    public boolean canJump(int[] nums) {


        /* set the goal to be the last element in the Array
        //  check each element before it to see if it can reach the goal. If it can, we bring the goal backwards to the current element, as once we reach this element we can reach the final goal
                          c  g
        // e.g.  1, 2, 0, 1, 0


        c can reach the goal, so all we have to do is reach c to meet the goal. We move g backwards

                       c  g
        // e.g.  1, 2, 0, 1, 0
        c cannot reach the current goal, we have to try a different value
                    c     g
        // e.g.  1, 2, 0, 1, 0
        c can now reach the current goal. We can move the current goal to c, as all we need to do is reach c to reach the extends


                 c   g      
        // e.g.  1, 2, 0, 1, 0
        ->
               g
        // e.g.  1, 2, 0, 1, 0

once g reaches the first element, we know we can traverse the whole array



*/

        int goal = nums.length-1;
        for(int i = nums.length-2; i >= 0;i--){
            if(i + nums[i] >= goal)goal = i;
        }
        return goal == 0;
    }
}

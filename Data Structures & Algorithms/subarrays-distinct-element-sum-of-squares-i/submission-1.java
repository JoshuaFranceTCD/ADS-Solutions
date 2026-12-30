class Solution {


    public int sumCounts(List<Integer> nums) {
        //brute force solution. Generate every subarray and find the number of distinct elements using a hashSet
        int count  =  0 ;
        for(int i = 0; i < nums.size(); i++){
            HashSet<Integer> window = new HashSet<>();
            for(int j = i; j < nums.size(); j++){
                window.add(nums.get(j));
                //System.out.println(window + ": " + window.size()*window.size());
                count+= window.size() * window.size();
            }
        }


        return count;

    }
}

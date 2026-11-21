class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int max = piles[0];
        for(int pile : piles){
            max = Math.max(max,pile);
        }
        if(max == 0) return 0;
        int l = 1, r = max;
        int k = l + (r-l)/2;

        int min = max;
        System.out.println("Max eating rate: " + max);

        while( l <= r){
            System.out.println("Testing k: " + k);

            long hours = 0;
            for(int pile : piles){
                int p = pile;
                /*
                while(p > 0){
                    hours++;
                    p -= k;
                }*/
                hours += (pile + k - 1) / k;
            }
            System.out.println("Takes " + hours + " hours");
            if(hours > h){
                l = k + 1;
            }
            else{
                min = k;
                r = k - 1;
            }
            k = l + (r-l)/2;
        }
        return min;
        
    }
}

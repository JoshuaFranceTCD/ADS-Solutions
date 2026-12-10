class Solution {
    //efficient solution: stack
    public int[] dailyTemperatures(int[] temperatures) {
        int N = temperatures.length;
        int[] result = new int[N];
        Stack<int[]> stack = new Stack<>();

/*
        the stack will be monotonincly decreasing (constantly decreasing).
        Once we find a temperature that is bigger 
        than the element at the top  of the stack
        (which is also the smallest), we can update 
        the result to be the differences of their indices. 
        We can repeat this for all elements in the stack smaller than the selected temperatures
*/
        for(int i = 0; i < N; i++){
            int t = temperatures[i];
            while(!stack.isEmpty() && t > stack.peek()[1]){
                int[] prev = stack.pop();
                result[prev[0]] = i - prev[0];
            }
            stack.push(new int[]{i,t});
            

        }
        return result;

        
    }
}

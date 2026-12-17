class Solution {
    public String frequencySort(String s) {

        HashMap<Character,Integer> freq = new HashMap<>();

        for(char c : s.toCharArray()){
            if(!freq.containsKey(c)){
                freq.put(c,0);
            }
            freq.put(c,freq.get(c) + 1);
        }
        ArrayList<int[]> sorted = new ArrayList<>();

        for(char c : freq.keySet()){
            sorted.add(new int[]{c,freq.get(c)});
        }
        sorted.sort((a,b) -> b[1] - a[1]);
        StringBuilder res = new StringBuilder();

        for(int [] c : sorted){
            for(int i = 0; i < c[1];i ++){
                res.append( (char)c[0]);
            }
        }
        return res.toString();

        
    }
}
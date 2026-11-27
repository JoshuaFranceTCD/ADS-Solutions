class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> grouped = new ArrayList<>();
        HashMap<String,List<String>> anagrams = new HashMap<>();

        for(String s : strs){
            char [] c = s.toCharArray();
            Arrays.sort(c);
            String pal = String.valueOf(c);
            if(!anagrams.containsKey(pal)){
                anagrams.put(pal,new ArrayList<String>());
            }
            anagrams.get(pal).add(s);
        }
        for(String s : anagrams.keySet()){
            grouped.add(anagrams.get(s));
        }
        return grouped;
    }



        
        
    }

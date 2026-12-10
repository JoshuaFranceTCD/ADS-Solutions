class TimeMap {

    HashMap<String, HashMap<Integer,String>> map;

    public TimeMap() {
        map = new HashMap<>();
        
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key, new HashMap<>());

        map.get(key).put(timestamp,value);
        
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) return "";
        HashMap<Integer,String> values = map.get(key);


        if(values.containsKey(timestamp)) return values.get(timestamp);

        int max = Integer.MIN_VALUE;
        

        for(int t : values.keySet()){
            if(t <= timestamp){
                max = Math.max(max,t);
            }
        }

        return max != Integer.MIN_VALUE ? values.get(max) : "";

    }
}

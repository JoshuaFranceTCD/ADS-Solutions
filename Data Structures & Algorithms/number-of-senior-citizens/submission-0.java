class Solution {
    public int countSeniors(String[] details) {
        int count = 0;

        for(String d : details){
            String age = d.substring(11,13);
            System.out.println(age);
            if(Integer.valueOf(age) > 60){
                count++;
            }

        }
        return count;
        
    }
}
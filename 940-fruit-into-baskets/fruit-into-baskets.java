class Solution {
    public int totalFruit(int[] fruits) {
        HashMap <Integer,Integer> map = new HashMap<>();
        int low = 0;
        int high = 0;

        int res = 0;

        for(high = 0; high <fruits.length; high++){
            
            map.put(fruits[high],map.getOrDefault(fruits[high],0)+1);
            
            while(map.size() > 2){
                map.put(fruits[low],map.getOrDefault(fruits[low],0)-1);
                if(map.getOrDefault(fruits[low],0)<=0){
                map.remove(fruits[low]);}
                low++;
            }
            int len = high - low + 1;
            res = Math.max(res,len);
        }
        return res;
    }

}
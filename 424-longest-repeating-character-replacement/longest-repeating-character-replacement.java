class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        int res = 0;

        int high = 0;
        int low = 0;
    
        for(high = 0; high< s.length(); high++){
           int len = high - low + 1;
           map.put(s.charAt(high),map.getOrDefault(s.charAt(high),0)+1);
           if((len - Collections.max(map.values()) ) <= k){
            res = Math.max(res,len);
           }
           else{
            while((len - Collections.max(map.values()) > k && low <s.length())){
                map.put(s.charAt(low),map.getOrDefault(s.charAt(low),0)-1);
                low++;
                len = high - low +1 ;

            }
           }

        }

return res;
        
    }
}
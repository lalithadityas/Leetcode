class Solution {
    public int countGoodSubstrings(String s) {
        int n = s.length(), k = 3, cnt = 0;
        if(n < k) return 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<k;i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        if(map.size() == k) 
            cnt++;
        for(int i=k;i<n;i++){
            char out = s.charAt(i-k);
            char in = s.charAt(i);
            map.put(out, map.get(out) - 1);
            if(map.get(out) == 0)   
                map.remove(out);
            
            map.put(in, map.getOrDefault(in, 0) + 1);
            if(map.size() == k) cnt++;
        }
        return cnt;
    }
}
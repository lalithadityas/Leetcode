class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length(), cnt = 0, maxCnt = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<k;i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            if("aeiou".indexOf(ch) != -1)   cnt++; 
            
        }
        maxCnt = cnt;
        for(int i=k;i<n;i++){
            char in = s.charAt(i);
            char out = s.charAt(i-k);
            map.put(in, map.getOrDefault(in, 0) + 1);
            map.put(out, map.get(out) - 1);
            if("aeiou".indexOf(out) != -1) cnt --;
            if(map.get(out) == 0) map.remove(out);
            if("aeiou".indexOf(in) != -1)   cnt++; 
            maxCnt = Math.max(cnt, maxCnt);
        }
        return maxCnt;
    }
}
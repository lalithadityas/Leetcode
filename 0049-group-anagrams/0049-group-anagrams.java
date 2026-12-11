class Solution {
    public static String getStringFrequency(String s){
        int[] cnt = new int[26];
        for(int i=0;i<s.length();i++){
            cnt[s.charAt(i) - 'a']++;
        }
        StringBuilder freqString = new StringBuilder();
        for(int i=0;i<26;i++){
            if(cnt[i] > 0)  freqString.append((char) ('a' + i)).append(cnt[i]);
        }
        return freqString.toString();
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String strFrequency = getStringFrequency(strs[i]);
            if(map.containsKey(strFrequency)){
                map.get(strFrequency).add(strs[i]);
            }
            else{
                List<String> strList = new ArrayList<>();
                strList.add(strs[i]);
                map.put(strFrequency, strList);
            }
        }
        return new ArrayList<>(map.values());
    }
}
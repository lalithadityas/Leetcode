class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String sortedStr = new String(arr);
            if(map.containsKey(sortedStr)){
                map.get(sortedStr).add(strs[i]);
            }
            else{
                List<String> strList = new ArrayList<>();
                strList.add(strs[i]);
                map.put(sortedStr, strList);
            }
        }
        return new ArrayList<>(map.values());
    }
}
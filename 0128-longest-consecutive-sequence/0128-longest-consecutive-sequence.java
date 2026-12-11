class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int cnt = 0, maxCnt = 0;
        for(int num : nums) set.add(num);
        for(int num : set){
            int current = num;
            if(!set.contains(current - 1)){
                cnt = 1;
                while(set.contains(current + 1)){
                    cnt++;
                    current++;
                }
                maxCnt = Math.max(cnt, maxCnt);
            }
        }
        return maxCnt;
    }
}
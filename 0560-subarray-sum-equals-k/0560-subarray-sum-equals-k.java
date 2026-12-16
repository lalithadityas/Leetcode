class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length, cnt = 0;
        HashMap<Integer, Integer> mp = new HashMap<>();
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i - 1] + nums[i];
        }

        for(int j=0;j<n;j++){
            if(prefix[j] == k)  cnt++;
            int val = prefix[j] - k;
            if(mp.containsKey(val)){
                cnt += mp.get(val);
            }
            mp.put(prefix[j], mp.getOrDefault(prefix[j], 0) + 1);
        }
        return cnt;
    }
}
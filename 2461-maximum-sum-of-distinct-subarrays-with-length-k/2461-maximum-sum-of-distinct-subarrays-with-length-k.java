class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long  sum = 0, maxSum = 0;
        if(n < k) return 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<k;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            sum += (long)nums[i];
        }
        if(map.size() == k) maxSum = sum;
        for(int i=k;i<n;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            map.put(nums[i - k], map.get(nums[i - k]) - 1);
            if(map.get(nums[i - k]) == 0) map.remove(nums[i - k]);
            sum += (long) nums[i] - nums[i - k];
            if(map.size() == k) maxSum = Math.max(sum, maxSum);
        }
        return maxSum;
    }
}
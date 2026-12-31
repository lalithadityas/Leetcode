class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length, k = target, left = 0, sum = 0, minLen = Integer.MAX_VALUE;
        for(int right = 0; right < n; right++){
            sum += nums[right];
            while(sum >= k){
                minLen = Math.min(right - left + 1, minLen);
                sum -= nums[left];
                left++;
            }
            
        }
        if(minLen == Integer.MAX_VALUE) return 0;
        return minLen;
    }
}
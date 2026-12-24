class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double avg = 0.0, maxAvg = 0.0;
        int sum = 0;
        for(int i=0;i<k;i++){
            sum += nums[i];
        }
        avg =(double) sum / k;
        maxAvg = avg;
        for(int i=k;i<n;i++){
            sum += nums[i] - nums[i - k];
            avg = (double) sum / k;
            maxAvg = Math.max(avg, maxAvg);
        }
        return maxAvg;
    }
}
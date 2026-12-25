class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int sum = 0, cnt = 0;
        double avg = 0.0;
        for(int i=0;i<k;i++){
            sum += arr[i];
        }
        avg = (double) sum / k;
        
        if(avg >= threshold) cnt++;
            
        for(int i=k;i<n;i++){
            sum += arr[i] - arr[i - k];
            avg = (double) sum / k;
            if(avg >= threshold) cnt++;
        }
        return cnt;
    }
}
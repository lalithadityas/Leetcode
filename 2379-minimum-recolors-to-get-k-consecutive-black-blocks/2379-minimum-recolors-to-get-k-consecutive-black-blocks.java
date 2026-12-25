class Solution {
    public int minimumRecolors(String blocks, int k) {
        int n = blocks.length();
        if(n < k)   return 0;
        int cnt = 0, minCnt = 0;
        for(int i=0;i<k;i++){
            if(blocks.charAt(i) =='W') cnt++;
        }
        minCnt = cnt;
        for(int i=k;i<n;i++){
            char in = blocks.charAt(i);            
            char out = blocks.charAt(i - k);     

            if(out == 'W') cnt--;       
            if(in == 'W') cnt++;    

            minCnt = Math.min(cnt, minCnt);
        }
        return minCnt;
    }
}
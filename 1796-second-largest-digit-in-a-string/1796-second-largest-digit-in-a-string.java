class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int num = 0, max = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                num = ch - '0';
                if(num > max){
                    max2 = max;
                    max = num;
                }
                if(num < max && num > max2){
                    max2 = num;
                }
            }
        }
        if(max2 != Integer.MIN_VALUE)   return max2;
        else return -1;
    }
}
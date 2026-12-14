class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
            char prevChar = s.charAt(i - 1);
            int val = prevChar +  (ch - '0');
            char ans = (char) val;
            str.append(ans);
            }
            else    str.append(ch);
        }
        return str.toString();
    }
}
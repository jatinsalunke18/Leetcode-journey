class Solution {
    public char shift(char ch,int i){
        return (char)(ch+i);
    }
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2==0) ans.append(s.charAt(i));
            else ans.append(shift(s.charAt(i-1),s.charAt(i)-'0'));
        }
        return ans.toString();
    }
}
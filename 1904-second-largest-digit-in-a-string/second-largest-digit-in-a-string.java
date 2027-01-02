class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                if(s.charAt(i)-'0'>max1){
                    max2 = max1;
                    max1 = s.charAt(i)-'0';
                }
                else if(s.charAt(i)-'0'<max1 && s.charAt(i)-'0'>max2){
                    max2 = s.charAt(i)-'0';
                }
            }
        }
        if(max2==max1) return -1;
        return max2;
    }
}
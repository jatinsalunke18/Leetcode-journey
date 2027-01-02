class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int n = s.charAt(i)-'0';
                if(n>max1){
                    max2 = max1;
                    max1 = n;
                }
                else if(n<max1 && n>max2){
                    max2 = n;
                }
            }
        }
        return max2;
    }
}
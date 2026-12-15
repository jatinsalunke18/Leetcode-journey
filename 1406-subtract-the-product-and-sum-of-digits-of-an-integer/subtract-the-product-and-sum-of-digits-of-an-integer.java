class Solution {
    public int addPro(int n,int sum,int pro){
        if(n==0) return pro-sum;
        int dig = n%10;
        return addPro(n/10,sum+dig,pro*dig);
    }
    public int subtractProductAndSum(int n) {
        return addPro(n,0,1);
    }
}
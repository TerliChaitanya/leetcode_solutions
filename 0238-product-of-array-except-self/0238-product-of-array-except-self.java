class Solution {
    public int[] productExceptSelf(int[] nums) {
        int total=1;
        int n=nums.length;
        int[] res=new int[n];
        res[0]=1;
        int[] suf=new int[n];
        suf[n-1]=1;
        for (int i=1;i<nums.length;i++){
            res[i]=res[i-1]*nums[i-1];
            suf[n-i-1]=suf[n-i]*nums[n-i];
        }
        for(int i=0;i<nums.length;i++){
            nums[i]=res[i]*suf[i];
        }
        return nums;
    }
}
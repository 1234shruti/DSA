class Solution {
    public int maxProduct(int[] nums) {
        int n=nums.length;
        int leftproduct=1;
        int rightproduct=1;
        
        int ans=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if (leftproduct == 0) {
                leftproduct = 1;
            }
            if(rightproduct==0){
                rightproduct=1;
            }

            leftproduct=leftproduct*nums[i];
            rightproduct=rightproduct*nums[n-1-i];
            ans=Math.max(ans,Math.max(leftproduct,rightproduct));
        }
        return ans;
    }
}
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int mxz=0;
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            
            if(nums[i]==1)
            {
                c++;
                mxz=Math.max(mxz,c);
                
            }
            else
                c=0;
        }
        return mxz;
    }
}
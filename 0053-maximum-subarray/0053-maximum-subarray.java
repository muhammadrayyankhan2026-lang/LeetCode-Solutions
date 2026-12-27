class Solution {
    public int maxSubArray(int[] nums) {
        int cs=0;
        int ms=Integer.MIN_VALUE;
        int c=0;
        int min=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<0)
                c++;
            min=Math.max(min,nums[i]);
        }
        for(int i=0;i<nums.length;i++)
        {
            cs+=nums[i];
            if(cs<0)
                cs=0;
            ms=Math.max(cs,ms);
        }
        if(c==nums.length)
            return min;
        return ms;
    }
}
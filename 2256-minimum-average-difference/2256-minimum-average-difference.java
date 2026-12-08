
class Solution {
    public int minimumAverageDifference(int[] nums) 
    {
        long total=0;
        for(int num:nums)
        {
            total+=num;
        }
        long leftSum=0;
        long min=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<nums.length;i++)
        {
            leftSum+=nums[i];
            total-=nums[i];
            long leftAvg=leftSum/(i+1);
            long rightAvg=0;
            if(i!=nums.length-1)
            {
                rightAvg=total/(nums.length-i-1);
            }
            long diff=Math.abs(leftAvg-rightAvg);
            if(diff<min)
            {
                min=diff;
                ans=i;
            }
        }
        return ans; }
}

class Solution {
    public int binary(int [] nums,int target,boolean first)
    {
        int lo=0;
        int hi=nums.length-1;
        int ans=-1;
        while(lo<=hi)
        {
            int m=(lo+hi)/2;
            if(nums[m]>target)
            {
                hi=m-1;
            }
            else if(nums[m]<target)
            {
                lo=m+1;
            }
            else if(nums[m]==target)
            {
                ans=m;
                if(first)
                {
                    hi=m-1;
                }
                else{
                    lo=m+1;
                }
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int f=binary(nums,target,true);
        int l=binary(nums,target,false);
        return new int[] {f,l};
    }
}
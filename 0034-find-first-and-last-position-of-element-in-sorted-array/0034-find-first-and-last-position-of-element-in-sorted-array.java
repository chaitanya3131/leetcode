
class Solution {
    public int[] searchRange(int[] nums, int target) {

        int first=-1;
        int last=-1;
        int low=0;
        int high=nums.length-1;
        int m=-1;

        // Find first occurrence
        while(low<=high)
        {
            m=(low+high)/2;

            if(nums[m]>target)
            {
                high=m-1;
            }
            else if(nums[m]<target)
            {
                low=m+1;
            }
            else
            {
                first=m;
                high=m-1;
            }
        }

        low=0;
        high=nums.length-1;

        // Find last occurrence
        while(low<=high)
        {
            m=(low+high)/2;

            if(nums[m]>target)
            {
                high=m-1;
            }
            else if(nums[m]<target)
            {
                low=m+1;
            }
            else
            {
                last=m;
                low=m+1;
            }
        }

        return new int[] {first,last};
    }
}

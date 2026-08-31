class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean flag=false;
        for(int i=0;i<nums.length;i++)
        { 
            int p=0;
            for(int j=0;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                {
                    p++;
                }
            }
            if(p>1)
            {
                flag=true;
            }
        }
        return flag;
    }
}
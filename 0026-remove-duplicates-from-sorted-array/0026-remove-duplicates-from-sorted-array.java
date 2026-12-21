class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int i=0;
        int k=1;

        if(n==0)
        {
            return 0;
        }

        while(i<n-1)
        {
            if(nums[i]!=nums[i+1])
            {
                nums[k]=nums[i+1];
                k++;
            }
            i++;
        }
        return k;
    }
}
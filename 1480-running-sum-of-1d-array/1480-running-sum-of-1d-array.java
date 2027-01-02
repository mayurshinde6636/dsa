class Solution {
    public int[] runningSum(int[] arr) {
        int n=arr.length;
        int []pre=new int[n];

        for(int i=0;i<n;i++)
        {
            int sum=0;
            for(int j=0;j<=i;j++)
            {
                sum=arr[j]+sum;
                
            }
            pre[i]=sum;
        }
        return pre;
    }
}
class Solution {
    public int maxSubArray(int[] arr) {
        int bestans=arr[0];
        int ans=arr[0];

        for(int i=1;i<arr.length;i++)
        {
            int v1=bestans+arr[i];
            int v2=arr[i];
            bestans=Math.max(v1,v2);
            ans=Math.max(ans,bestans);

        }
        return ans;
    }
}
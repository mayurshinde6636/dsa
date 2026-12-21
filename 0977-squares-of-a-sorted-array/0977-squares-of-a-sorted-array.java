class Solution {
    public int[] sortedSquares(int[] arr) {
        int n=arr.length;
        int i=0;
        int j=n-1;
        int k=n-1;

        int [] result=new int[n];

        while(i<=j)
        {
            if(arr[i]*arr[i]>arr[j]*arr[j])
            {
                result[k]=arr[i]*arr[i];
                i++;
            }
            else
            {
                result[k]=arr[j]*arr[j];
                j--;
            }
            k--;
        }
        return result;
    }
}
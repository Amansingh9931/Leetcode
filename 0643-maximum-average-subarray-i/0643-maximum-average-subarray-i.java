class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long sum=0;
        int n=nums.length;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }

        int i=k;
        long ans=sum;
        while(i<n){
            sum+=nums[i]-nums[i-k];
            ans=Math.max(ans,sum);
            i++;
        }
        return (double)ans/k;
    }
}
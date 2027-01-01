class Solution {
    public int majorityElement(int[] nums) {
        int ele=Integer.MAX_VALUE;
        int cnt=0;

        for(int i:nums){
            if(cnt==0){
                ele=i;
                cnt=1;
            }else if(ele==i)cnt++;
            else cnt--;
        }
        return ele;
    }
}
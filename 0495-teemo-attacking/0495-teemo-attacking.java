class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int n=timeSeries.length;
        int sec=0;
        for(int i=0;i<n-1;i++){
            sec+=Math.min(duration,timeSeries[i+1]-timeSeries[i]);
        }
        sec+=duration;
        return sec;
    }
}
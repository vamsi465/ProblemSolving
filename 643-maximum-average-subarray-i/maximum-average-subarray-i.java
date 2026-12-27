class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int curr_sum=0;
        double max=Integer.MIN_VALUE;
        double curr_avg;
        for(int i=0;i<k;i++) {
            curr_sum+=nums[i];
        }
           curr_avg=(double)curr_sum/k;
            max=curr_avg;
        for(int i=k;i<nums.length;i++) {
            curr_sum=curr_sum-nums[i-k]+nums[i];
            curr_avg=(double)curr_sum/k;
            max=Math.max(curr_avg,max);
        }
        return max;
    }
}
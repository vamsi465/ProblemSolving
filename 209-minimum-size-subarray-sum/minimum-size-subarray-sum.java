class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min=Integer.MAX_VALUE;
        int sum=0;
        int left=0;
        int right;
        for(right=0;right<nums.length;right++) {
            sum+=nums[right];
            while(sum>=target) {
               min=Math.min(min,right-left+1);
               sum=sum-nums[left];
               left++;
            }
        } 
        if(min>nums.length) {
            return 0;
        }
        return min;
    }
}
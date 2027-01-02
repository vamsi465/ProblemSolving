class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       int j=0;
       int current_sum=0;
       int max=0;
       while(j<nums.length) {
        if(nums[j]==1) {
            current_sum++;
        }
        else {
            max=Math.max(max,current_sum);
            current_sum=0;
        }
        j++;
       }
        max=Math.max(max,current_sum);
       return max;
    }
}
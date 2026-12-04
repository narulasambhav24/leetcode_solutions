class Solution {
    private int atmost(int[] nums, int goal){
        if(goal < 0) return 0;
        int n = nums.length;
        int i = 0, j = 0;
        int sum = 0;
        int count = 0;
        while(j < n){
            sum += nums[j];
            while(sum > goal){
                sum -= nums[i];
                i = i + 1;
            }
            count += j-i+1;
            j = j + 1;
        }
        return count;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atmost(nums, goal) - atmost(nums, goal-1);
    }
}
class Solution {
    public int atMostGoal(int[] nums, int goal){
        if(goal < 0) return 0;
        int i = 0, j = 0;
        int n = nums.length;
        int currSum = 0;
        int count = 0;
        while(j < n){
            currSum += nums[j];
            while(currSum > goal){
                currSum -= nums[i];
                i++;
            }
            count += j-i+1;
            j++;
        }
        return count;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atMostGoal(nums, goal) - atMostGoal(nums, goal-1);
    }
}
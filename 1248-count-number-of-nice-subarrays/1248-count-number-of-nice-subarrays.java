class Solution {
    public int atmost(int[] nums, int k){
        if(k < 0) return 0;
        int i = 0, j = 0;
        int count = 0;
        int sum = 0;
        int n = nums.length;
        while(j < n){
            sum += (nums[j] % 2);
            while(sum > k){
                sum -= (nums[i] % 2);
                i++;
            }
            count += j-i+1;
            j++;
        }
        return count;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return atmost(nums, k) - atmost(nums, k-1);
    }
}
class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        for(int i = 1; i < n; i++){
            nums[i] += nums[i-1];
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            if(nums[i] == k){
                count++;
            }
            int rem = nums[i] - k;
            if(map.containsKey(rem)){
                count += map.get(rem);
            }
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        return count;
    }
}
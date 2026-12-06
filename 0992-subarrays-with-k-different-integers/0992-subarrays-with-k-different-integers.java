class Solution {
    public int atMost(int[] nums, int k){
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        int i = 0, j = 0;
        int n = nums.length;
        while(j < n){
            map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
            while(map.size() > k){
                int ele = nums[i];
                map.put(ele, map.get(ele)-1);
                if(map.get(ele) == 0) map.remove(ele);
                i++;
            }
            count += (j-i+1);
            j++;
        }
        return count;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k-1);
    }
}
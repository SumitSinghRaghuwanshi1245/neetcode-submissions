class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> h = new HashMap<>();
        for (int i=0; i<nums.length; i++){
            int req_num = target - nums[i];
            if(h.containsKey(req_num)){
                int[] arr = {h.get(req_num), i};
                return arr;
            }
            h.put(nums[i], i);
        }
        return null;
    }
}

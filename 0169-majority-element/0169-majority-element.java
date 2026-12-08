class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer, Integer> hmap = new HashMap<>();

        int res = 0;
        int count = 0;

        int i = 0;
        for(i = 0; i < nums.length; i++){
            hmap.put(nums[i], hmap.getOrDefault(nums[i], 0) + 1);

        }

        for(i = 0; i < nums.length; i++){
            if(hmap.get(nums[i]) > count){
                count = hmap.get(nums[i]);
                res = nums[i];
            }
        }

        return res;
        
    }
}
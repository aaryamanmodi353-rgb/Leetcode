class Solution {

    public static List<Integer> addList(int nums[], int x, int y, int l, int r){

        List<Integer> t = new ArrayList<>();

        t.add(nums[x]);
        t.add(nums[y]);
        t.add(nums[l]);
        t.add(nums[r]);

        return t;
    }
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> res = new ArrayList<>();

        if(nums == null || nums.length < 4){

            return res;

        }

   
        Arrays.sort(nums);

        int i = 0;
        for(i = 0; i < nums.length - 3; i++){

            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }

        for(int j = i + 1; j < nums.length - 2; j++){

            if(j > i + 1 && nums[j] == nums[j - 1]){
                continue;
            }

            int left = j + 1;
            int right = nums.length - 1;

            while(left < right){

                long curr = (long)nums[i] + nums[j] + nums[left] + nums[right];

                if(curr == target){

                    List<Integer> lst = addList(nums, i, j, left, right);
                    res.add(new ArrayList<>(lst));

                    left++;
                    right--;

                    while(left < right && nums[left] == nums[left - 1]){
                        left++;
                    }

                    while(left < right && nums[right] == nums[right + 1]){
                        right--;
                    }

                }

                else if(curr < target){
                   left++;
                }
                
                else{
                    right--;
                }
                
            }
        }


        }

        return res;
        
    }
}
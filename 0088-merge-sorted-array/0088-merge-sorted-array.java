class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        if(nums1.length == 0 && nums2.length == 0){
            return;
        }



        int left = m - 1;
        int right = n - 1;

       


        int j = 1;
        while(left >= 0 && right >= 0){
            
            if(nums1[left] > nums2[right]){
                nums1[m + n - j] = nums1[left];
                left--;
                j++;

            }
            else{
                nums1[m + n - j ] = nums2[right];
                right--;
                j++;

            }
        }

        while(right >= 0){
            nums1[m + n - j] = nums2[right];
            right--;
            j++;
        }

        
    }
}
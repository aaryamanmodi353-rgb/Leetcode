class Solution {
    public int[] plusOne(int[] digits) {

        int i = 0;
        for(i = digits.length - 1; i >= 0; i--){

            if(digits[i] < 9){
                digits[i]++;
                return digits;
            }

            digits[i] = 0;
        }
        
    

    int digitsnew[] = new int[digits.length + 1];

    digitsnew[0] = 1;

    return digitsnew;

    }
}
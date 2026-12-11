//66. Plus One
class Solution {
    public int[] plusOne(int[] digits) {
        int i = digits.length - 1;
        int j = digits.length - 2;
        if(digits[i] < 9){
            digits[i] = digits[i] + 1;
            return digits;
        } else {
            digits[i] = 0;
            while( j >= 0){
                if(digits[j] < 9){
                    digits[j] = digits[j] + 1;
                    return digits;
                } else {
                    digits[j] = 0;             
                    --j;
                }
            }
        }
       
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}

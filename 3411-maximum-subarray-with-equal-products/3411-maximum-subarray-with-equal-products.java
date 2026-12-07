class Solution {
    private long gcd(long a , long b){
        return b == 0 ? a : gcd(b,a%b);
    }
    public int maxLength(int[] nums) {
        int len = 0;
        for(int i = 0 ; i < nums.length; i++){
            long prodVal = nums[i];
            long gcdVal = nums[i];
            long lcmVal = nums[i];
            for(int j = i+1; j < nums.length; j++){
                prodVal = prodVal * nums[j];
                gcdVal = gcd(gcdVal , nums[j]);
                lcmVal = (lcmVal * nums[j])/gcd(lcmVal, nums[j]);
                if(prodVal > gcdVal * lcmVal){
                    break;
                }
                if(prodVal == gcdVal * lcmVal){
                    len = Math.max(len , j - i + 1);
                }
            }
        }
        return len;
    }
}
class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length ;
        int Ltotal = 0;
        int Total = 0;

        for(int i = 0 ; i < n ; i++){
            Total += nums[i];
        }

        int Rtotal = 0;

        for(int i = 0 ; i < n ; i++){
            Rtotal = Total - Ltotal - nums[i];
            if(Rtotal == Ltotal){
                return i;
            }    
            Ltotal += nums[i];
        }
        return -1;
    }
}
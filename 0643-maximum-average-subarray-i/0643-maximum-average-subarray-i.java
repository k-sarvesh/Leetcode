class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0 ;
        for(int i = 0 ; i < k ; i++){
            sum += nums[i];
        }
        double avg = sum/k;
        double maxAvg = avg;
        for(int i = k ; i < nums.length ; i++){
            sum += nums[i];
            sum -= nums[i-k];
            avg = sum/k;

            maxAvg = Math.max(maxAvg , avg);
        }
        return maxAvg;
    }
}
class Solution {
    public int largestAltitude(int[] gain) {
        int maxSum = 0;
        int sum = 0;
        int n = gain.length + 1;

        for(int i = 0; i < n - 1; i++){
            sum += gain[i];
            maxSum = Math.max(maxSum , sum);
        }
        return maxSum;
    }
}
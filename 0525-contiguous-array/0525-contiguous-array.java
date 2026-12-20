class Solution {
    public int findMaxLength(int[] nums) {
        int maxLength = 0;
        int sum = 0;
        HashMap<Integer , Integer> hash = new HashMap<>();

        hash.put(0, -1);

        for(int i = 0 ;i < nums.length ; i++){
            if(nums[i] == 0){
                nums[i] = -1;
            }
            sum += nums[i];
            if(hash.containsKey(sum)){
                maxLength = Math.max(maxLength, i - hash.getOrDefault(sum, 0));
            }
            else{
                hash.put(sum , i);
            }
        }
        return maxLength;
    }
}
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> sv = new HashSet<>();

        for(int i = 0 ; i < nums.length ; i++){
            if(sv.contains(nums[i])){
                return true;
            }
            sv.add(nums[i]);

            if(sv.size() > k){
                sv.remove(nums[i-k]);
            }
        }
        return false;
    }
}
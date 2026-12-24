class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int count = 0;
        HashMap<Integer , Integer> hm = new HashMap<>();
        int prefix = 0;

        hm.put(0,1);
        for(int i : nums){
            prefix = (((prefix + i) % k)+k)%k;
            count += hm.getOrDefault(prefix,0);
            
            hm.put(prefix, hm.getOrDefault(prefix, 0) + 1);
        }
        return count;
    }
}
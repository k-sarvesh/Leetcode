class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result , nums, new ArrayList<>() );
        return result;
        
    }
    static void backtrack(List<List<Integer>> result, int[] nums , List<Integer> sum ){
        if(sum.size() == nums.length ){
            result.add(new ArrayList<>(sum));
        }
        else{
            for(int i = 0 ; i < nums.length ; i++){
                if(sum.contains(nums[i])) continue;
                sum.add(nums[i]);
                backtrack(result , nums , sum);
                sum.remove(sum.size() - 1);
            }
        }
        
    }
}
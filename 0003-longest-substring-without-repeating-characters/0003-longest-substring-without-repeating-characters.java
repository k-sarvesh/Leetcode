class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int count = 0;
        int left = 0;
        Set<Character> set = new HashSet<>();

        for(int right = 0 ; right < s.length() ; right++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            count = right - left + 1;
            maxLength = maxLength > count ? maxLength : count;
        }

        return maxLength;
    }
}
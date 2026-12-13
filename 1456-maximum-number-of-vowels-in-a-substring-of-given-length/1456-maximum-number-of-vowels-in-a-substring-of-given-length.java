class Solution {
    public int maxVowels(String s, int k) {
        Set<Character> set = new HashSet<>(
            Arrays.asList('a', 'e', 'i', 'o', 'u')
        );
        int count = 0;

        for(int i = 0 ; i < k ; i++){
            if(set.contains(s.charAt(i))){
                count++;
            }
        }
        int maxCount = count;

        for(int i = k ; i < s.length() ; i++){
            if(set.contains(s.charAt(i-k))){
                count--;
            }

            if(set.contains(s.charAt(i))){
                count++;
            }
            maxCount = Math.max(maxCount , count);

            if(maxCount == k ) return k;
        }

        return maxCount;
    }
}
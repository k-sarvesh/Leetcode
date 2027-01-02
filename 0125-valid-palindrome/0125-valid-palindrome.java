class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        s = s.toLowerCase().replace(" " , "").replaceAll("\\p{Punct}", "");
        int end = s.length()-1;
        while(start < end){
            if(s.charAt(start) != s.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
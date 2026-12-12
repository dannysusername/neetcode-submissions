class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int best = 0;
        int curSize = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        if(s.length() == 1) {
            return 1;
        } else if(s.length() == 0) {
            return 0;
        }

        while(right < s.length()) {

            char rightChar = s.charAt(right);

            if(map.containsKey(rightChar)) {
                left = Math.max(left, map.get(rightChar) + 1);
                curSize = right - left;
            } 

            map.put(s.charAt(right), right);
            right++;
            curSize++;

            if(curSize > best) {
                best = curSize;
            }

        }

        return best;
    }
}

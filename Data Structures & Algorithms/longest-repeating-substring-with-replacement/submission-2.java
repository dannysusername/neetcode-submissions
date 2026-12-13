class Solution {
    public int characterReplacement(String s, int k) {
        if (k > s.length()) {
            return k;
        }

        int left = 0;
        int right = 0;
        int best = 0;
        int maxCount = 0;
        
        // AAABAB, k = 1
        HashMap<Character, Integer> map = new HashMap<>();

        while(right < s.length()) {
            char rightChar = s.charAt(right);
            // save right character
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);
            // put the right char in the map OR update it and increment the count
            maxCount = Math.max(maxCount, map.get(rightChar));
            // save the max count of the most common character

            // while the window is invalid (window size - count of most common char is greater than the amount of replacements)
            while((right - left + 1) - maxCount > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                left++;
            }

            best = Math.max(best, right - left + 1);
            right++;

        }

        return best;

    }
}

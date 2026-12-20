class Solution {
    public int calculateScore(String word, String chars, int[] limits) {

        int[] freq = new int[26];
        int score = 0;

        for (int i = 0; i < chars.length(); i++) {
            freq[chars.charAt(i) - 'a'] = limits[i];
        }

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (freq[ch - 'a'] > 0) {
                score++;
                freq[ch - 'a']--;
            }
        }

        return score;
    }
}


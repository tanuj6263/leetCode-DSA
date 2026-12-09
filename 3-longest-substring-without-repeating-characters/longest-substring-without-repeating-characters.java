class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> tata = new HashSet<>();
        int n = s.length();
        int i = 0, j = 0, max = 0;

        while (j < n) {
            char ch = s.charAt(j);
            if (!tata.contains(ch)) {
                tata.add(ch);
                j++;
                max = Math.max(max, j - i);
            } else {
                tata.remove(s.charAt(i));
                i++;
            }
        }
        return max;
    }
}

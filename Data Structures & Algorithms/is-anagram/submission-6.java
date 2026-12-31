class Solution {
    public boolean isAnagram(String s, String t) {
        
        if(s.length() != t.length())
            return false;

        int[] hashing = new int[27];

        for(int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            hashing[ch1 - 96]++;
            hashing[ch2 - 96]--;
        }

        for(int i : hashing)
            if(i > 0 || i < 0)
                return false;

        return true;
    }
}

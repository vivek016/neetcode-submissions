class Solution {
    public boolean isAnagram(String s, String t) {
            if(s.length() != t.length())
                return false;
            
            int[] hashing = new int[123];

            for(int i = 0; i < s.length(); i++) {
                char ch_s = s.charAt(i);
                hashing[ch_s]++;
            }
            for (int j = 0; j < t.length(); j++) {
                char ch_t = t.charAt(j);
                hashing[ch_t]--;
            }

            for(int k = 0; k < hashing.length; k++) {
                if(hashing[k] > 0)
                    return false;
            }
            return true;
    }
}

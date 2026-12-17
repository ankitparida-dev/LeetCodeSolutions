class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];

        for(char ch : s.toCharArray())
            freq[ch - 'a']++;

        int max = 0, index = 0;

        for(int i = 0; i < 26; i++) {
            if(freq[i] > max) {
                max = freq[i];
                index = i;
            }
        }

        if(max > (s.length() + 1) / 2)
            return "";

        char[] ans = new char[s.length()];
        int i = 0;

        while(freq[index] > 0) {
            ans[i] = (char)(index + 'a');
            i += 2;
            freq[index]--;
        }

        for(int j = 0; j < 26; j++) {
            while(freq[j] > 0) {
                if(i >= ans.length)
                    i = 1;

                ans[i] = (char)(j + 'a');
                i += 2;
                freq[j]--;
            }
        }

        return new String(ans);
    }
}
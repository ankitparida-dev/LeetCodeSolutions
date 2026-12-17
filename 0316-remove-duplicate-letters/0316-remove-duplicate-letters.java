class Solution {
    public String removeDuplicateLetters(String s) {
        int[] count = new int[26];
        boolean[] visited = new boolean[26];

        for(char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }

        Stack<Character> st = new Stack<>();

        for(char ch : s.toCharArray()) {
            count[ch - 'a']--;

            if(visited[ch - 'a']) {
                continue;
            }

            while(!st.isEmpty() &&
                  st.peek() > ch &&
                  count[st.peek() - 'a'] > 0) {

                visited[st.pop() - 'a'] = false;
            }

            st.push(ch);
            visited[ch - 'a'] = true;
        }

        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()) {
            ans.insert(0, st.pop());
        }

        return ans.toString();
    }
}
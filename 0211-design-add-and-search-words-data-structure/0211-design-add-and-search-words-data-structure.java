class WordDictionary {

    class Node {
        Node[] child = new Node[26];
        boolean isEnd = false;
    }

    Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;

        for(int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if(curr.child[idx] == null) {
                curr.child[idx] = new Node();
            }

            curr = curr.child[idx];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    public boolean dfs(Node curr, String word, int i) {

        if(i == word.length()) {
            return curr.isEnd;
        }

        char ch = word.charAt(i);

        if(ch == '.') {
            for(int j = 0; j < 26; j++) {
                if(curr.child[j] != null &&
                   dfs(curr.child[j], word, i + 1)) {
                    return true;
                }
            }
            return false;
        }

        int idx = ch - 'a';

        if(curr.child[idx] == null) {
            return false;
        }

        return dfs(curr.child[idx], word, i + 1);
    }
}
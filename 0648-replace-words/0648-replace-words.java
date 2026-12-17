class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {

        HashSet<String> set = new HashSet<>(dictionary);

        String[] words = sentence.split(" ");
        StringBuilder ans = new StringBuilder();

        for(String word : words) {

            String temp = word;

            for(int i = 1; i <= word.length(); i++) {

                String prefix = word.substring(0, i);

                if(set.contains(prefix)) {
                    temp = prefix;
                    break;
                }
            }

            ans.append(temp).append(" ");
        }

        return ans.toString().trim();
    }
}
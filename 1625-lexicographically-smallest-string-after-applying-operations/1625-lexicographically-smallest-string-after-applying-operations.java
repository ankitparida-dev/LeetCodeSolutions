class Solution {
    public String findLexSmallestString(String s, int a, int b) {
        Queue<String> q = new LinkedList<>();
        HashSet<String> set = new HashSet<>();

        q.add(s);
        set.add(s);

        String ans = s;

        while(!q.isEmpty()) {
            String str = q.poll();

            if(str.compareTo(ans) < 0)
                ans = str;

            char[] arr = str.toCharArray();

            for(int i = 1; i < arr.length; i += 2)
                arr[i] = (char)('0' + (arr[i] - '0' + a) % 10);

            String add = new String(arr);

            if(set.add(add))
                q.add(add);

            String rotate = str.substring(str.length() - b) +
                            str.substring(0, str.length() - b);

            if(set.add(rotate))
                q.add(rotate);
        }

        return ans;
    }
}
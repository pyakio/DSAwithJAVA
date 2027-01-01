class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            union(parent, size, pair.get(0), pair.get(1));
        }

        int[] freq = new int[n * 26];
        int[] rootOf = new int[n];

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            rootOf[i] = root;
            freq[root * 26 + s.charAt(i) - 'a']++;
        }

        int[] nextChar = new int[n];
        char[] ans = new char[n];

        for (int i = 0; i < n; i++) {
            int root = rootOf[i];
            int base = root * 26;
            int c = nextChar[root];

            while (freq[base + c] == 0) {
                c++;
            }

            ans[i] = (char) ('a' + c);
            freq[base + c]--;
            nextChar[root] = c;
        }

        return new String(ans);
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] size, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }
}
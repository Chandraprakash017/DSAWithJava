import java.util.*;

class Solution {
    static class UnionFind {
        int[] parent;
        int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return;

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        UnionFind uf = new UnionFind(n);

        for (List<Integer> pair : pairs) {
            uf.union(pair.get(0), pair.get(1));
        }

        // Group indices by their connected component root.
        // Since we iterate i from 0 to n - 1, indices in each list are already sorted ascending.
        Map<Integer, List<Integer>> components = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            components.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] result = new char[n];
        for (List<Integer> indices : components.values()) {
            char[] chars = new char[indices.size()];
            for (int i = 0; i < indices.size(); i++) {
                chars[i] = s.charAt(indices.get(i));
            }
            Arrays.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars[i];
            }
        }

        return new String(result);
    }
}
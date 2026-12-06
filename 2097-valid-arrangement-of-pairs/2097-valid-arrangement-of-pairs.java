import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }

        // Find Eulerian path start if outDegree - inDegree == 1
        int start = pairs[0][0];
        for (int u : outDeg.keySet()) {
            int out = outDeg.getOrDefault(u, 0);
            int in = inDeg.getOrDefault(u, 0);
            if (out - in == 1) {
                start = u;
                break;
            }
        }

        List<int[]> path = new ArrayList<>();
        dfs(start, adj, path);
        Collections.reverse(path);

        return path.toArray(new int[pairs.length][]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<int[]> path) {
        Deque<Integer> edges = adj.get(u);
        while (edges != null && !edges.isEmpty()) {
            int v = edges.pollFirst();
            dfs(v, adj, path);
            path.add(new int[]{u, v});
        }
    }
}
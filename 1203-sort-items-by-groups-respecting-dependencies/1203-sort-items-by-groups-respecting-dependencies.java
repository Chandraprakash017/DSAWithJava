import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give each ungrouped item (-1) its own unique group ID
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        // 2. Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[nextGroupId];
        for (int i = 0; i < nextGroupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                // Item dependency: prev -> curr
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                // Group dependency: group[prev] -> group[curr]
                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupInDegree[currGroup]++;
                }
            }
        }

        // 3. Topological sort for groups and items
        List<Integer> sortedGroups = topoSort(groupGraph, groupInDegree, nextGroupId);
        if (sortedGroups.size() < nextGroupId) {
            return new int[0];
        }

        List<Integer> sortedItems = topoSort(itemGraph, itemInDegree, n);
        if (sortedItems.size() < n) {
            return new int[0];
        }

        // 4. Bucket sorted items by group ID and emit in sorted group order
        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : sortedItems) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> groupItems = itemsByGroup.get(g);
            if (groupItems != null) {
                for (int item : groupItems) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(totalNodes);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        int[] itemGroup = new int[n];
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                itemGroup[i] = nextGroupId++;
            } else {
                itemGroup[i] = group[i];
            }
        }

        int totalGroups = nextGroupId;

        List<List<Integer>> groupAdj = new ArrayList<>(totalGroups);
        int[] groupIndegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupAdj.add(new ArrayList<>());
        }

        List<List<Integer>> itemAdj = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int gCurr = itemGroup[curr];
            for (int prev : beforeItems.get(curr)) {
                // Item dependency: prev -> curr
                itemAdj.get(prev).add(curr);
                itemIndegree[curr]++;

                // Group dependency: group[prev] -> group[curr]
                int gPrev = itemGroup[prev];
                if (gPrev != gCurr) {
                    groupAdj.get(gPrev).add(gCurr);
                    groupIndegree[gCurr]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupAdj, groupIndegree, totalGroups);
        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemAdj, itemIndegree, n);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : itemOrder) {
            itemsByGroup.computeIfAbsent(itemGroup[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> items = itemsByGroup.get(g);
            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] indegree, int nodeCount) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodeCount; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(nodeCount);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                indegree[v]--;
                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return order;
    }
}
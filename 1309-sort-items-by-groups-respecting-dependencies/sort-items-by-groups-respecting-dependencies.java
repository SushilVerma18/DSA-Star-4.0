
class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        // Items belonging to each group
        List<Integer>[] groupItems = new ArrayList[m];

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
            groupItems[i] = new ArrayList<>();
        }

        // Store items in their respective groups
        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        // Build item and group dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    itemGraph[prev].add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Topological sort of items inside each group
        int[] ans = new int[n];
        int index = 0;

        for (int g : sortedGroups) {

            List<Integer> sortedItems =
                topoSortItems(groupItems[g], itemGraph, itemIndegree);

            if (sortedItems.size() != groupItems[g].size()) {
                return new int[0];
            }

            for (int item : sortedItems) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    // Topological sorting of groups
    private List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree, int size) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }

    // Topological sorting of items within one group
    private List<Integer> topoSortItems(
        List<Integer> items,
        List<Integer>[] graph,
        int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int item : items) {
            if (indegree[item] == 0) {
                queue.offer(item);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}

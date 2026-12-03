
class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        // Step 3: Create indegree arrays
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 4: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int j : beforeItems.get(i)) {

                // Item dependency: j -> i
                itemGraph[j].add(i);
                itemIndegree[i]++;

                // Group dependency
                if (group[j] != group[i]) {
                    groupGraph[group[j]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 5: Topological sort of groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 6: Topological sort of items
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Step 7: Store items group-wise
        List<Integer>[] groupItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int item : itemOrder) {
            groupItems[group[item]].add(item);
        }

        // Step 8: Combine groups in topological order
        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupItems[g]) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    // Kahn's Algorithm
    public List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree, int size) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        List<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            ans.add(node);

            for (int neighbor : graph[node]) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        return ans;
    }
}

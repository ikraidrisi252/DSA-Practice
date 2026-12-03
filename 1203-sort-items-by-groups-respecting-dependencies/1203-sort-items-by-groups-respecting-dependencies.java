class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. -1 walo ko naya group do
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // group -> uske items
        List<List<Integer>> groupItems = new ArrayList<>();
        for (int i = 0; i < m; i++) groupItems.add(new ArrayList<>());
        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // 2. Graphs banao
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[m];
        for (int i = 0; i < m; i++) groupGraph.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {
                if (group[before] == group[i]) {
                    // same group -> item edge
                    itemGraph.get(before).add(i);
                    itemIndegree[i]++;
                } else {
                    // different group -> group edge
                    groupGraph.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // 3. Group topo sort - Kahn's
        List<Integer> groupOrder = topo(groupGraph, groupIndegree, m);
        if (groupOrder.size() != m) return new int[0];

        // 4. Item topo sort - sirf same-group edges se
        // Hum pure item graph ka topo karte hai, phir group order me filter karenge
        // Isse per-group cycle bhi pakda jayega
        List<Integer> itemOrder = topo(itemGraph, itemIndegree, n);
        if (itemOrder.size() != n) return new int[0];

        // 5. Group order ke hisaab se items arrange karo
        // itemOrder ko group-wise bucket me daalo
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int item : itemOrder) {
            map.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] ans = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            if (map.containsKey(g)) {
                for (int item : map.get(g)) {
                    ans[idx++] = item;
                }
            }
        }
        return ans;
    }

    private List<Integer> topo(List<List<Integer>> graph, int[] indegree, int size) {
        List<Integer> res = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) q.offer(i);
        }
        while (!q.isEmpty()) {
            int cur = q.poll();
            res.add(cur);
            for (int nxt : graph.get(cur)) {
                if (--indegree[nxt] == 0) q.offer(nxt);
            }
        }
        return res;
    }
}
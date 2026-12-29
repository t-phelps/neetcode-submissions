class Solution {
    public int countComponents(int n, int[][] edges) {
        Map<Integer, List<Integer>> graph = getGraph(n, edges);
        Set<Integer> visited = new HashSet<>();
        int count = 0;
        for(int i = 0; i < n; i++) {
            if(!visited.contains(i)) {
                dfs(i, visited, graph);
                count++;
            }
        }
        return count;
    }

    private static void dfs(int n, Set<Integer> visited, Map<Integer, List<Integer>> graph) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(n);
        visited.add(n);
        while(!stack.isEmpty()) {
            int curr = stack.pop();
            for(int neighbor: graph.get(curr)) {
                if(visited.add(neighbor)) {
                    stack.push(neighbor);
                }
            }
        }
    }

    private static Map<Integer, List<Integer>> getGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for(int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++) {
            int from = edges[i][0];
            int to = edges[i][1];
            graph.get(from).add(to);
            graph.get(to).add(from);
        }
        return graph;
    }
}

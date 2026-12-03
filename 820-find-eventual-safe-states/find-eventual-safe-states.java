class Solution {
    int unvisited = 0;
    int visiting = 1;
    int safe = 2;
    public List<Integer> eventualSafeNodes(int[][] graph) {
        // 0 - unvisited
        // 1 - visiting
        // 2 - safe
        int[] states = new int[graph.length];
        List<Integer> res = new ArrayList<>();
        for(int i = 0; i<graph.length; i++){
            if(dfs(i, graph, states)) res.add(i);
        }
        return res;
    }
    private boolean dfs(int current, int[][] graph, int[] states){
        if(states[current] != unvisited) return states[current]==safe;
        states[current] = visiting;
        for(int n : graph[current]){
            if(!dfs(n, graph, states)) return false;
        }
        states[current]=safe;
        return true;
    } 
}